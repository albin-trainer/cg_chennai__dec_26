package com.example.service;

import com.example.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> getAllProducts();

    Optional<Product> getProductById(int prodId);

    Product createProduct(Product product);

    Optional<Product> updateProduct(int prodId, Product product);

    boolean deleteProduct(int prodId);

    List<Product> findByProdNameLike(String prodName);
}
