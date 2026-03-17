package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductRepository repository;

    // Category search
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return repository.findByCategory(category);
    }

    // Price filter
    @GetMapping("/filter")
    public List<Product> filterPrice(@RequestParam double min, @RequestParam double max) {
        return repository.findByPriceBetween(min, max);
    }

    // Sorting by price
    @GetMapping("/sorted")
    public List<Product> sortedProducts() {
        return repository.sortByPrice();
    }

    // Expensive products
    @GetMapping("/expensive/{price}")
    public List<Product> expensiveProducts(@PathVariable double price) {
        return repository.expensiveProducts(price);
    }
}