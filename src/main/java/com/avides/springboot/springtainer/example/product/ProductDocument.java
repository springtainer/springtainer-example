package com.avides.springboot.springtainer.example.product;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductDocument
{
    public static final String INDEX = "products";

    private String id;

    private String name;

    private String description;
}
