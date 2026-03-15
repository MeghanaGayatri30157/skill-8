package com.example.productsearch.config;

import com.example.productsearch.entity.Product;
import com.example.productsearch.repository.ProductRepository;
import org.springframework.context.annotation.*;
import org.springframework.boot.CommandLineRunner;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(ProductRepository repo) {
        return args -> {

            repo.save(new Product("iPhone", "Electronics", 90000));
            repo.save(new Product("Laptop", "Electronics", 70000));
            repo.save(new Product("Shoes", "Fashion", 3000));
            repo.save(new Product("Refrigerator", "Home", 25000));
            repo.save(new Product("Watch", "Fashion", 5000));

        };
    }
}