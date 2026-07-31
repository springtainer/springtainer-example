package com.avides.springboot.springtainer.example.config;

import org.apache.hc.core5.http.HttpHost;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.json.jackson.Jackson3JsonpMapper;
import co.elastic.clients.transport.rest5_client.Rest5ClientTransport;
import co.elastic.clients.transport.rest5_client.low_level.Rest5Client;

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
        var restClient = Rest5Client.builder(new HttpHost(host, port)).build();
        return new ElasticsearchClient(new Rest5ClientTransport(restClient, new Jackson3JsonpMapper()));
    }
}
