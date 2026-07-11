package com.avides.springboot.springtainer.example.auditlog;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.avides.springboot.springtainer.example.AbstractIT;

class AuditLogIT extends AbstractIT
{
    @Test
    void auditLog_unknownProduct_returnsEmptyList()
    {
        var auditLog = restTemplate.getForObject("/products/999999/audit-log", AuditLogEntry[].class);

        assertThat(auditLog).isEmpty();
    }
}
