package com.avides.springboot.springtainer.example.auditlog;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface AuditLogRepository extends MongoRepository<AuditLogEntry, String>
{
    List<AuditLogEntry> findByProductId(long productId);
}
