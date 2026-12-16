package com.example.service.impl;

import com.example.dto.ReviewDTO;
import com.example.model.Product;
import com.example.model.Review;
import com.example.repository.ProductRepository;
import com.example.repository.ReviewRepository;
import com.example.service.ReviewService;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImpl implements ReviewService {
    private final ReviewRepository reviewRepository;
   private final ProductRepository productRepository;
    public ReviewServiceImpl(ReviewRepository reviewRepository, ProductRepository productRepository) {
        this.reviewRepository = reviewRepository;
        this.productRepository=productRepository;
    }

    @Override
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    @Override
    public Optional<Review> getReviewById(int revId) {
        return reviewRepository.findById(revId);
    }

    @Override
    public Review createReview(ReviewDTO reviewDto) {
        Product product = productRepository.findById(reviewDto.getProductId()).orElseThrow(()-> new RuntimeException("Product id not found"));
        Review review=new Review();
        BeanUtils.copyProperties(reviewDto, review);
        review.setProduct(product);
        return reviewRepository.save(review);
    }

    @Override
    public Optional<Review> updateReview(int revId, Review review) {
        return reviewRepository.findById(revId).map(existingReview -> {
            existingReview.setReviwerName(review.getReviwerName());
            existingReview.setReview(review.getReview());
            existingReview.setProduct(review.getProduct());
            return reviewRepository.save(existingReview);
        });
    }

    @Override
    public boolean deleteReview(int revId) {
        if (!reviewRepository.existsById(revId)) {
            return false;
        }
        reviewRepository.deleteById(revId);
        return true;
    }
}
