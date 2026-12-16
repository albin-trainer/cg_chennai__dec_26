package com.cg.collections;

import java.util.HashMap;
public class MapExamples1 {
    HashMap<String,Integer> cart= new HashMap<>();
public static void main(String[] args) {
    MapExamples1 e=new MapExamples1();
    e.addItemsToCart("Apple",1);
    e.addItemsToCart("Orange",2);
    e.addItemsToCart("Apple",2) ; //quantity shud  update to 3 for apple
    e.addItemsToCart("Orange",5);
}

 void  addItemsToCart(String itemName,int quantity){

}

void display(){
  //iterate the map  
}

}
