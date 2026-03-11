package com.example.demo.service;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import jakarta.validation.Valid;

import java.util.List;

public interface ProductService {
    ProductResponse create(@Valid ProductRequest request);

    List<ProductResponse> findAll();

    ProductResponse findById(Integer id);

    void deleteById(Integer id);

    List<ProductResponse> findProductsBetweenPrices(Integer minPrice, Integer maxPrice);
}
