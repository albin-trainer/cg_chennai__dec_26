package com.cg.streams;

import java.util.ArrayList;
import java.util.List;

public class StreamEx1 {
public static void main(String[] args) {
     Product p1=new Product(101, "Bottle", 300, 3.5f);
    Product p2=new Product(102, "Mobile", 50000, 4.5f);
    Product p3=new Product(103, "Watch", 1000, 3.9f);
    Product p4=new Product(104, "Bag", 700, 4.1f);
    Product p5=new Product(105, "Ear pods", 3000, 4.2f);
    List<Product>list= new ArrayList<>();
    list.add(p1);
    list.add(p2);
    list.add(p3);
    list.add(p4);
    list.add(p5);
    //list.removeIf((p->p.getPrice()<=10000);

    list.stream().filter(p->p.getPrice()<=10000).forEach(p->System.out.println(p.getProdName()));
}
}
