package com.avides.springboot.springtainer.example.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.amazonaws.Protocol;
import com.amazonaws.services.s3.AmazonS3;
import com.avides.springboot.springtainer.awss3mock.AmazonS3Helper;

@Configuration
public class S3Config
{
    public static final String REPORTS_BUCKET = "reports";

    @Bean
    public AmazonS3 amazonS3(@Value("${embedded.container.awss3mock.endpoint.http.url}") String endpoint)
    {
        var amazonS3 = AmazonS3Helper.buildAmazonS3(endpoint, Protocol.HTTP);

        if (!amazonS3.doesBucketExistV2(REPORTS_BUCKET))
        {
            amazonS3.createBucket(REPORTS_BUCKET);
        }

        return amazonS3;
    }
}
