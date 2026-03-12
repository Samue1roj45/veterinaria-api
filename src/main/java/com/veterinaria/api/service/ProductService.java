package com.veterinaria.api.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import com.veterinaria.api.model.Product;

public interface ProductService {

    Flux<Product> findAll();
    Mono<Product> findById(Long id);
    Mono<Product> save(Product product);
    Mono<Product> update(Long id, Product product);
    Mono<Void> delete(Long id);
}
