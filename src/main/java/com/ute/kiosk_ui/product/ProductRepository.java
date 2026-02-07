package com.ute.kiosk_ui.product;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ProductRepository
        extends MongoRepository<Product, String> {

    Optional<Product> findBySlug(String slug);
}
