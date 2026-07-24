package com.avides.springboot.springtainer.example.product.event;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.avides.springboot.springtainer.example.auditlog.AuditLogService;
import com.avides.springboot.springtainer.example.config.RabbitConfig;
import com.avides.springboot.springtainer.example.enrichment.EnrichmentClient;
import com.avides.springboot.springtainer.example.report.ReportStorageService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProductEventListener
{
    private final AuditLogService auditLogService;

    private final EnrichmentClient enrichmentClient;

    private final ReportStorageService reportStorageService;

    @RabbitListener(queues = RabbitConfig.PRODUCT_CREATED_QUEUE)
    public void onProductCreated(ProductCreatedEvent event)
    {
        auditLogService.record(event.productId(), "PRODUCT_CREATED");

        var enrichment = enrichmentClient.fetchEnrichment(event.productId());
        reportStorageService.storeReport(event.productId(), enrichment);
    }
}
