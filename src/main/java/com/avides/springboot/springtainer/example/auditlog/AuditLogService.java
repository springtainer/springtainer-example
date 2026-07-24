package com.avides.springboot.springtainer.example.auditlog;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuditLogService
{
    private final AuditLogRepository auditLogRepository;

    public void record(long productId, String action)
    {
        auditLogRepository.save(new AuditLogEntry(null, productId, action, Instant.now()));
    }

    public List<AuditLogEntry> findForProduct(long productId)
    {
        return auditLogRepository.findByProductId(productId);
    }
}
