package com.example.dto;

public class ReviewDTO {
    private String reviwerName;
    private String review;
    private float rating;
    private int productId;

    public String getReviwerName() {
        return reviwerName;
    }

    public void setReviwerName(String reviwerName) {
        this.reviwerName = reviwerName;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }
}
