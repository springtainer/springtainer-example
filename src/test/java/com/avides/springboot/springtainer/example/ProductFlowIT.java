package com.avides.springboot.springtainer.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

import java.math.BigDecimal;
import java.time.Duration;

import org.junit.jupiter.api.Test;

import com.avides.springboot.springtainer.example.auditlog.AuditLogEntry;
import com.avides.springboot.springtainer.example.product.Product;
import com.avides.springboot.springtainer.example.product.ProductDocument;

class ProductFlowIT extends AbstractIT
{
    @Test
    void testFullProductFlow()
    {
        var request = new Product(null, "Demo Chair", "A comfortable chair", new BigDecimal("49.99"));

        var created = restTemplate.postForObject("/products", request, Product.class);
        assertThat(created.getId()).isNotNull();

        // MySQL + Redis cache-aside read
        var fetched = restTemplate.getForObject("/products/" + created.getId(), Product.class);
        assertThat(fetched.getName()).isEqualTo("Demo Chair");

        // Elasticsearch search
        await().atMost(Duration.ofSeconds(10)).untilAsserted(() ->
        {
            var results = restTemplate.getForObject("/products/search?q=Demo", ProductDocument[].class);
            assertThat(results).extracting(ProductDocument::getName).contains("Demo Chair");
        });

        // MongoDB audit log, populated asynchronously by the RabbitMQ listener
        await().atMost(Duration.ofSeconds(10)).untilAsserted(() ->
        {
            var auditLog = restTemplate.getForObject("/products/" + created.getId() + "/audit-log", AuditLogEntry[].class);
            assertThat(auditLog).extracting(AuditLogEntry::getAction).contains("PRODUCT_CREATED");
        });

        // AWS S3 Mock report, populated asynchronously after the MockServer-backed enrichment call
        await().atMost(Duration.ofSeconds(10)).untilAsserted(() ->
        {
            var report = restTemplate.getForObject("/products/" + created.getId() + "/report", String.class);
            assertThat(report).contains("mocked-enrichment-service");
        });
    }
}
