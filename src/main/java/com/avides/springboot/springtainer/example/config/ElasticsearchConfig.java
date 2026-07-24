package com.avides.springboot.springtainer.example.config;

import org.apache.http.HttpHost;
import org.elasticsearch.client.RestClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchClients;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;

@Configuration
public class ElasticsearchConfig
{
    @Value("${embedded.container.elasticsearch.host}")
    private String host;

    @Value("${embedded.container.elasticsearch.http-port}")
    private int port;

    @SuppressWarnings("resource")
    @Bean
    public ElasticsearchOperations elasticsearchOperations()
    {
        var restClient = RestClient.builder(new HttpHost(host, port)).build();
        var client = ElasticsearchClients.createImperative(restClient);
        return new ElasticsearchTemplate(client);
    }
}
