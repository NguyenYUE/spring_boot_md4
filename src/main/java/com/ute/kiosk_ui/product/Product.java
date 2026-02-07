package com.ute.kiosk_ui.product;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "products")
public class Product {

    @Id
    private String id;

    private String slug;
    private String title;
    private String badge;
    private String description;
    private String price;
    private String highlight;
    private String imageUrl;
    private List<String> features;
    private String category;
}
