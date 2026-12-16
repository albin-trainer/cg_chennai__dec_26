package com.cg.lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
public class Ex3 {
public static void main(String[] args) {
    List<Integer> nums=new ArrayList<>();
    nums.add(10);
    nums.add(43);
    nums.add(45);
    nums.add(67);
    nums.add(66);
    nums.add(89);
    nums.add(53);
    nums.add(24);
    nums.add(99);
    System.out.println(nums);
    Predicate<Integer> predicate=n -> n%2==0;
    nums.removeIf(predicate);
    System.out.println(nums);
    Consumer<Integer> consumer=(n)->System.out.println("---"+n+"----");
    nums.forEach(consumer);
}
}
