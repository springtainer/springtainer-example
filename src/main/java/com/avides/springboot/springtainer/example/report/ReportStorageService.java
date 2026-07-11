package com.avides.springboot.springtainer.example.report;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.amazonaws.Protocol;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.avides.springboot.springtainer.awss3mock.AmazonS3Helper;

@Service
public class ReportStorageService
{
    private static final String BUCKET = "reports";

    private final AmazonS3 amazonS3;

    public ReportStorageService(@Value("${embedded.container.awss3mock.endpoint.http.url}") String endpoint)
    {
        this.amazonS3 = AmazonS3Helper.buildAmazonS3(endpoint, Protocol.HTTP);

        if (!amazonS3.doesBucketExistV2(BUCKET))
        {
            amazonS3.createBucket(BUCKET);
        }
    }

    public void storeReport(long productId, String content)
    {
        var bytes = content.getBytes(StandardCharsets.UTF_8);
        var metadata = new ObjectMetadata();
        metadata.setContentLength(bytes.length);
        amazonS3.putObject(BUCKET, reportKey(productId), new ByteArrayInputStream(bytes), metadata);
    }

    public String fetchReport(long productId)
    {
        try (var object = amazonS3.getObject(BUCKET, reportKey(productId)))
        {
            return new String(object.getObjectContent().readAllBytes(), StandardCharsets.UTF_8);
        }
        catch (IOException e)
        {
            throw new UncheckedIOException(e);
        }
    }

    private String reportKey(long productId)
    {
        return "product-" + productId + "-report.json";
    }
}
