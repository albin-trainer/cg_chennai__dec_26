package com.cg.lambdas;

public class Ex2 {
public static void main(String[] args) {
    //Create a lambda for Calculator and pass it to doTask method
    Calculator c= (a,b)->a+b;
    doTask(c, 10,10);

    System.out.println(c.task(3,5));
}
static void doTask(Calculator c, float x, float y){
    System.out.println(c.task(x, y));
}
}
//This annotation works only during compilation not at runtime 
@FunctionalInterface  //This will ensure this is the functional interface
interface Calculator{
    float task(float a, float b);
   //  void f1();
}