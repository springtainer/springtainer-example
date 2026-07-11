package com.avides.springboot.springtainer.example.enrichment;

import org.mockserver.client.MockServerClient;
import org.mockserver.model.HttpRequest;
import org.mockserver.model.HttpResponse;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

/**
 * Registers a default MockServer expectation for the enrichment endpoint on startup, so the demo works out of the box
 * without any manual MockServer setup.
 */
@Component
@RequiredArgsConstructor
public class EnrichmentMockSetup implements ApplicationRunner
{
    private final MockServerClient mockServerClient;

    @Override
    public void run(ApplicationArguments args)
    {
        mockServerClient.when(HttpRequest.request().withMethod("GET").withPath("/enrichment/.*"))
                .respond(HttpResponse.response().withStatusCode(200).withBody("{\"origin\":\"mocked-enrichment-service\"}"));
    }
}
