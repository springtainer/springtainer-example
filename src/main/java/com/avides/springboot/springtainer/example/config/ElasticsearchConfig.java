package com.avides.springboot.springtainer.example.config;

import org.apache.http.HttpHost;
import org.elasticsearch.client.RestClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.json.jackson.Jackson3JsonpMapper;
import co.elastic.clients.transport.rest_client.RestClientTransport;

@Configuration
public class ElasticsearchConfig
{
    @Value("${embedded.container.elasticsearch.host}")
    private String host;

    @Value("${embedded.container.elasticsearch.http-port}")
    private int port;

    @SuppressWarnings("resource")
    @Bean
    public ElasticsearchClient elasticsearchClient()
    {
        var restClient = RestClient.builder(new HttpHost(host, port)).build();
        return new ElasticsearchClient(new RestClientTransport(restClient, new Jackson3JsonpMapper()));
    }
}
