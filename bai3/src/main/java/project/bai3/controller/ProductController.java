package project.bai3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class ProductController {
    @GetMapping("/products")
    public List<String> getAllProducts() {
        return List.of("Product 1", "Product 2", "Product 3");
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to the Product API!";
    }
}
