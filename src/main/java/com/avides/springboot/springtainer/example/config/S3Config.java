package com.avides.springboot.springtainer.example.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.avides.springboot.springtainer.awss3mock.AmazonS3Helper;
import com.avides.springboot.springtainer.awss3mock.Protocol;

import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.CreateBucketRequest;
import software.amazon.awssdk.services.s3.model.HeadBucketRequest;
import software.amazon.awssdk.services.s3.model.NoSuchBucketException;

@Configuration
public class S3Config
{
    public static final String REPORTS_BUCKET = "reports";

    @Bean
    public S3Client s3Client(@Value("${embedded.container.awss3mock.endpoint.http.url}") String endpoint)
    {
        var s3Client = AmazonS3Helper.buildS3Client(endpoint, Protocol.HTTP);

        try
        {
            s3Client.headBucket(HeadBucketRequest.builder().bucket(REPORTS_BUCKET).build());
        }
        catch (NoSuchBucketException e)
        {
            s3Client.createBucket(CreateBucketRequest.builder().bucket(REPORTS_BUCKET).build());
        }

        return s3Client;
    }
}
