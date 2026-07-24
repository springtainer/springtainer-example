package com.avides.springboot.springtainer.example.product;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.avides.springboot.springtainer.example.auditlog.AuditLogEntry;
import com.avides.springboot.springtainer.example.auditlog.AuditLogService;
import com.avides.springboot.springtainer.example.report.ReportStorageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController
{
    private final ProductService productService;

    private final AuditLogService auditLogService;

    private final ReportStorageService reportStorageService;

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product product)
    {
        return ResponseEntity.ok(productService.create(product));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable long id)
    {
        return productService.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<ProductDocument> search(@RequestParam String q)
    {
        return productService.search(q);
    }

    @GetMapping("/{id}/audit-log")
    public List<AuditLogEntry> auditLog(@PathVariable long id)
    {
        return auditLogService.findForProduct(id);
    }

    @GetMapping("/{id}/report")
    public ResponseEntity<String> report(@PathVariable long id)
    {
        return reportStorageService.fetchReport(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
