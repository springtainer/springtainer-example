package com.avides.springboot.springtainer.example.report;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.http.HttpStatus.NOT_FOUND;

import org.junit.jupiter.api.Test;

import com.avides.springboot.springtainer.example.AbstractIT;

class ReportIT extends AbstractIT
{
    @Test
    void report_unknownProduct_returns404()
    {
        var response = restTemplate.getForEntity("/products/999999/report", String.class);

        assertThat(response.getStatusCode()).isEqualTo(NOT_FOUND);
    }
}
