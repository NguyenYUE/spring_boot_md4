package com.ute.kiosk_ui.product;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private final ProductRepository productRepository;

    // ✅ GET all
    @GetMapping
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    // ✅ GET by slug
    @GetMapping("/{slug}")
    public Product getBySlug(@PathVariable String slug) {
        return productRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Product not found: " + slug));
    }

    // ✅ POST create
    @PostMapping
    public Product create(@RequestBody Product product) {
        product.setId(null); // đảm bảo tạo mới
        return productRepository.save(product);
    }

    // ✅ PUT update by id
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable String id, @RequestBody Product body) {
        return productRepository.findById(id)
                .map(existing -> {
                    // update các field
                    existing.setTitle(body.getTitle());
                    existing.setSlug(body.getSlug());
                    existing.setBadge(body.getBadge());
                    existing.setDescription(body.getDescription());
                    existing.setPrice(body.getPrice());
                    existing.setHighlight(body.getHighlight());
                    existing.setImageUrl(body.getImageUrl());
                    existing.setCategory(body.getCategory());
                    return ResponseEntity.ok(productRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ DELETE by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!productRepository.existsById(id)) return ResponseEntity.notFound().build();
        productRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
