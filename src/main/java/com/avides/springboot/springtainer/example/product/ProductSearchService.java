package com.avides.springboot.springtainer.example.product;

import java.util.List;

import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductSearchService
{
    private final ElasticsearchOperations elasticsearchOperations;

    public void index(Product product)
    {
        var document = new ProductDocument(String.valueOf(product.getId()), product.getName(), product.getDescription());
        elasticsearchOperations.save(document);
        elasticsearchOperations.indexOps(ProductDocument.class).refresh();
    }

    public List<ProductDocument> search(String query)
    {
        var criteriaQuery = new CriteriaQuery(Criteria.where("name").contains(query));
        return elasticsearchOperations.search(criteriaQuery, ProductDocument.class).stream().map(SearchHit::getContent).toList();
    }
}
