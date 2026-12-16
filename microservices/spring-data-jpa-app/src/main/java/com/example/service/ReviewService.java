package com.example.service;

import com.example.dto.ReviewDTO;
import com.example.model.Review;

import java.util.List;
import java.util.Optional;

public interface ReviewService {
    List<Review> getAllReviews();

    Optional<Review> getReviewById(int revId);

    Review createReview(ReviewDTO reviewdto);

    Optional<Review> updateReview(int revId, Review review);

    boolean deleteReview(int revId);
}
