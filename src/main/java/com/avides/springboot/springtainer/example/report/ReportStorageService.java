package com.avides.springboot.springtainer.example.report;

import static com.avides.springboot.springtainer.example.config.S3Config.REPORTS_BUCKET;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import com.amazonaws.services.s3.model.ObjectMetadata;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReportStorageService
{
    private final AmazonS3 amazonS3;

    public void storeReport(long productId, String content)
    {
        var bytes = content.getBytes(StandardCharsets.UTF_8);
        var metadata = new ObjectMetadata();
        metadata.setContentLength(bytes.length);
        amazonS3.putObject(REPORTS_BUCKET, reportKey(productId), new ByteArrayInputStream(bytes), metadata);
    }

    public Optional<String> fetchReport(long productId)
    {
        try (var object = amazonS3.getObject(REPORTS_BUCKET, reportKey(productId)))
        {
            return Optional.of(new String(object.getObjectContent().readAllBytes(), StandardCharsets.UTF_8));
        }
        catch (AmazonS3Exception e)
        {
            if (e.getStatusCode() == 404)
            {
                return Optional.empty();
            }

            throw e;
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
