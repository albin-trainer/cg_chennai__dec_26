package com.example.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
@Entity
public class Review {
    @Id
    @GeneratedValue
private int revId;
private String reviwerName;
private String review;
private float rating;
@ManyToOne
@JsonIgnore
private Product product;
public int getRevId() {
    return revId;
}
public void setRevId(int revId) {
    this.revId = revId;
}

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
public Product getProduct() {
    return product;
}
public void setProduct(Product product) {
    this.product = product;
}
public float getRating() {
    return rating;
}
public void setRating(float rating) {
    this.rating = rating;
}


}
