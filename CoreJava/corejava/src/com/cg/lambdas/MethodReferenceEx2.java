package com.cg.lambdas;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class MethodReferenceEx2 {
public static void main(String[] args) {
    List<Integer> nums=Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15);

    nums.forEach(System.out::println);
    
   System.out.println("**************");
    Consumer<Integer> c=System.out::println;
    nums.forEach(c);

}
}
