package com.example.service.impl;

import com.example.model.Product;
import com.example.repository.ProductRepository;
import com.example.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAllProducts() {
          //internally fires sql 
          //select * from Product
          //store the result in the product obj
          //store the prod obj in a ArrayList<Product>
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> getProductById(int prodId) {
        return productRepository.findById(prodId);
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Optional<Product> updateProduct(int prodId, Product product) {
        return productRepository.findById(prodId).map(existingProduct -> {
            existingProduct.setProdName(product.getProdName());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setReviews(product.getReviews());
            return productRepository.save(existingProduct);
        });
    }

    @Override
    public boolean deleteProduct(int prodId) {
        if (!productRepository.existsById(prodId)) {
            return false;
        }
        productRepository.deleteById(prodId);
        return true;
    }

    @Override
    public List<Product> findByProdNameLike(String prodName) {
        return productRepository.findByProdNameLike(prodName);
    }
}
