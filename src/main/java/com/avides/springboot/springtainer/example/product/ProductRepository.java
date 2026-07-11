package com.avides.springboot.springtainer.example.product;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class ProductRepository
{
    private final JdbcTemplate jdbcTemplate;

    public Product save(Product product)
    {
        var keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection ->
        {
            PreparedStatement statement = connection
                    .prepareStatement("INSERT INTO product (name, description, price) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, product.getName());
            statement.setString(2, product.getDescription());
            statement.setBigDecimal(3, product.getPrice());
            return statement;
        }, keyHolder);

        product.setId(keyHolder.getKey().longValue());
        return product;
    }

    public Optional<Product> findById(long id)
    {
        return jdbcTemplate.query("SELECT id, name, description, price FROM product WHERE id = ?", this::mapRow, Long.valueOf(id)).stream().findFirst();
    }

    private Product mapRow(ResultSet resultSet, int rowNum) throws SQLException
    {
        return new Product(Long.valueOf(resultSet.getLong("id")), resultSet.getString("name"), resultSet.getString("description"), resultSet
                .getBigDecimal("price"));
    }
}
