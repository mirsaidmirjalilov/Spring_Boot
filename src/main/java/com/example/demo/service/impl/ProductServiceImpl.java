package com.example.demo.service.impl;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.entity_domain.Product;
import com.example.demo.exceptions.DataNotFoundException;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductResponse create(ProductRequest request) {
        Product product = new Product(request.name(), request.price());
        Product saved = repository.save(product);

        return new ProductResponse(saved.getId(), saved.getName(), saved.getPrice());
    }

    @Override
    public List<ProductResponse> findAll() {
        return repository.findAll().stream()
                .map(product ->
                        new ProductResponse(
                                product.getId(),
                                product.getName(),
                                product.getPrice()
                        )).toList();
    }

    @Override
    public ProductResponse findById(Integer id) {
        Product product = repository.findById(id).orElseThrow(
                () -> new DataNotFoundException("not found")
        );
        return new ProductResponse(product.getId(), product.getName(), product.getPrice());
    }

    @Override
    public void deleteById(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        }
        throw new DataNotFoundException("not found");
    }

    @Override
    public List<ProductResponse> findProductsBetweenPrices(Integer minPrice, Integer maxPrice) {
        return repository.findProductsByPriceBetween(minPrice, maxPrice).stream()
                .map(product -> new ProductResponse(product.getId(), product.getName(), product.getPrice()))
                .toList();
    }
}
