package com.avides.springboot.springtainer.example.report;

import static com.avides.springboot.springtainer.example.config.S3Config.REPORTS_BUCKET;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.NoSuchKeyException;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
@RequiredArgsConstructor
public class ReportStorageService
{
    private final S3Client s3Client;

    public void storeReport(long productId, String content)
    {
        var bytes = content.getBytes(StandardCharsets.UTF_8);
        var request = PutObjectRequest.builder().bucket(REPORTS_BUCKET).key(reportKey(productId)).build();
        s3Client.putObject(request, RequestBody.fromBytes(bytes));
    }

    public Optional<String> fetchReport(long productId)
    {
        try
        {
            var request = GetObjectRequest.builder().bucket(REPORTS_BUCKET).key(reportKey(productId)).build();
            try (var responseStream = s3Client.getObject(request))
            {
                return Optional.of(new String(responseStream.readAllBytes(), StandardCharsets.UTF_8));
            }
        }
        catch (NoSuchKeyException e)
        {
            return Optional.empty();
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
