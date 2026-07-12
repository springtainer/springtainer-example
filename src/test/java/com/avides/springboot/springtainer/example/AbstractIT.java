package com.avides.springboot.springtainer.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.avides.springboot.springtainer.example.auditlog.AuditLogRepository;
import com.avides.springboot.springtainer.example.config.RabbitConfig;
import com.avides.springboot.springtainer.example.config.S3Config;
import com.avides.springboot.springtainer.example.product.ProductDocument;

import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;

@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public abstract class AbstractIT
{
    @Autowired
    protected TestRestTemplate restTemplate;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ElasticsearchOperations elasticsearchOperations;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private RedisConnectionFactory redisConnectionFactory;

    @Autowired
    private AmqpAdmin amqpAdmin;

    @Autowired
    private S3Client s3Client;

    @AfterEach
    void cleanupMysql()
    {
        jdbcTemplate.execute("TRUNCATE TABLE product");
    }

    @AfterEach
    void cleanupElasticsearch()
    {
        var indexOps = elasticsearchOperations.indexOps(ProductDocument.class);
        indexOps.delete();
        indexOps.create();
    }

    @AfterEach
    void cleanupMongoDb()
    {
        auditLogRepository.deleteAll();
    }

    @AfterEach
    void cleanupRedis()
    {
        try (var connection = redisConnectionFactory.getConnection())
        {
            connection.serverCommands().flushDb();
        }
    }

    @AfterEach
    void cleanupRabbitMq()
    {
        amqpAdmin.purgeQueue(RabbitConfig.PRODUCT_CREATED_QUEUE);
    }

    @AfterEach
    void cleanupS3()
    {
        var request = ListObjectsV2Request.builder().bucket(S3Config.REPORTS_BUCKET).build();
        s3Client.listObjectsV2(request)
            .contents()
            .forEach(object -> s3Client.deleteObject(DeleteObjectRequest.builder().bucket(S3Config.REPORTS_BUCKET).key(object.key()).build()));
    }
}
