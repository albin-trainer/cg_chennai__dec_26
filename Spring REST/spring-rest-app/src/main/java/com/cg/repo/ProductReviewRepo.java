package com.cg.repo;

import java.util.ArrayList;
import java.util.List;

import com.cg.model.Product;
import com.cg.model.Review;

public class ProductReviewRepo {

    public List<Product> getProducts() {
        List<Product> products = new ArrayList<>();

        Product product1 = new Product();
        product1.setProdId(1);
        product1.setProdName("Laptop");
        product1.setPrice(55000.0f);
        List<Review> reviews1 = new ArrayList<>();
        reviews1.add(createReview(101, "Excellent performance", 4.8f, "Amit"));
        product1.setReviews(reviews1);

        Product product2 = new Product();
        product2.setProdId(2);
        product2.setProdName("Smartphone");
        product2.setPrice(25000.0f);
        List<Review> reviews2 = new ArrayList<>();
        reviews2.add(createReview(102, "Great camera and battery", 4.6f, "Neha"));
        product2.setReviews(reviews2);

        Product product3 = new Product();
        product3.setProdId(3);
        product3.setProdName("Headphones");
        product3.setPrice(3000.0f);
        List<Review> reviews3 = new ArrayList<>();
        reviews3.add(createReview(103, "Good sound quality", 4.3f, "Rahul"));
        product3.setReviews(reviews3);

        Product product4 = new Product();
        product4.setProdId(4);
        product4.setProdName("Smart Watch");
        product4.setPrice(8000.0f);
        List<Review> reviews4 = new ArrayList<>();
        reviews4.add(createReview(104, "Useful fitness features", 4.5f, "Priya"));
        product4.setReviews(reviews4);

        Product product5 = new Product();
        product5.setProdId(5);
        product5.setProdName("Tablet");
        product5.setPrice(18000.0f);
        List<Review> reviews5 = new ArrayList<>();
        reviews5.add(createReview(105, "Perfect for reading", 4.4f, "Vikram"));
        product5.setReviews(reviews5);

        products.add(product1);
        products.add(product2);
        products.add(product3);
        products.add(product4);
        products.add(product5);
        return products;
    }

    private Review createReview(int revId, String reviewText, float rating, String reviewerName) {
        Review review = new Review();
        review.setRevId(revId);
        review.setReview(reviewText);
        review.setRating(rating);
        review.setReviewerName(reviewerName);
        return review;
    }
}
