package com.cg.service;

import com.cg.model.Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired 
    private Environment env;

    public List<Product> getProducts() {
        String port=env.getProperty("local.server.port");
        return List.of(
                new Product(100, "Laptop", 75000.0f, port),
                new Product(101, "Mobile", 25000.0f,port),
                new Product(102, "Headphones", 3000.0f, port)
        );
    }
}
