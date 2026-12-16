package com.cg.streams;

public class Product {
private int id;
private String prodName;
private float price;
private float ratings;
public Product(int id, String prodName, float price, float ratings) {
    this.id = id;
    this.prodName = prodName;
    this.price = price;
    this.ratings = ratings;
}
public int getId() {
    return id;
}
public void setId(int id) {
    this.id = id;
}
public String getProdName() {
    return prodName;
}
public void setProdName(String prodName) {
    this.prodName = prodName;
}
public float getPrice() {
    return price;
}
public void setPrice(float price) {
    this.price = price;
}
public float getRatings() {
    return ratings;
}
public void setRatings(float ratings) {
    this.ratings = ratings;
}


}
