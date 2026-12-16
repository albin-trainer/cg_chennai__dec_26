package com.cg.lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class MethodReferenceEx1 {
public static void main(String[] args) {
    List<String> list= new ArrayList<>();
    list.add("Chennai");
    list.add("Kanyakumari");
    list.add("Trivandrun");
    list.add("Mumbai");
    list.add("Bangalore");
    list.add("Pune");
    //Predicate<String> predicate= s->s.length()<5;
    Predicate<String> predicate= MethodReferenceEx1::checkLength;
    list.removeIf(predicate);
    System.out.println(list);
    //here use method ref for forEach 
}

static boolean checkLength(String s){
    return s.length()<5;
}
static  void print(String city){
    System.out.println("******"+city+"**********");
}
}
