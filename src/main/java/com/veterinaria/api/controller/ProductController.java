package com.veterinaria.api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import com.veterinaria.api.dto.ProductDTO;
import com.veterinaria.api.mapper.ProductMapper;
import com.veterinaria.api.service.ProductService;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;
    private final ProductMapper mapper;

    @GetMapping
    public Flux<ProductDTO> getAll() {
        return service.findAll().map(mapper::toDTO);
    }

    @GetMapping("/{id}")
    public Mono<ProductDTO> getById(@PathVariable Long id) {
        return service.findById(id).map(mapper::toDTO);
    }

    @PostMapping
    public Mono<ProductDTO> create(@RequestBody ProductDTO dto) {
        return service.save(mapper.toEntity(dto)).map(mapper::toDTO);
    }

    @PutMapping("/{id}")
    public Mono<ProductDTO> update(@PathVariable Long id,
                                   @RequestBody ProductDTO dto) {
        return service.update(id, mapper.toEntity(dto)).map(mapper::toDTO);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return service.delete(id);
    }
}
