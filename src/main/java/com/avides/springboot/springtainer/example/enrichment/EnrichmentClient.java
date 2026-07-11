package com.avides.springboot.springtainer.example.enrichment;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class EnrichmentClient
{
    private final RestTemplate restTemplate = new RestTemplate();

    private final String mockServerUrl;

    public EnrichmentClient(@Value("${embedded.container.mockserver.url}") String mockServerUrl)
    {
        this.mockServerUrl = mockServerUrl;
    }

    public String fetchEnrichment(long productId)
    {
        return restTemplate.getForObject(mockServerUrl + "/enrichment/" + productId, String.class);
    }
}
