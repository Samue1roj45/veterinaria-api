package com.veterinaria.api.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import com.veterinaria.api.model.Product;

public interface ProductRepository extends ReactiveCrudRepository<Product, Long> {
}
