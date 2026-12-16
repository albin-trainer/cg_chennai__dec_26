package com.cg.api;

import com.cg.model.Product;
import com.cg.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductAPI {

    private final ProductService productService;

    public ProductAPI(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products/{pid}")
    public Product getProduct(@PathVariable int pid) {
        return productService.getProducts().stream()
                .filter(product -> product.getId() == pid)
                .findFirst().get();
    }
}
