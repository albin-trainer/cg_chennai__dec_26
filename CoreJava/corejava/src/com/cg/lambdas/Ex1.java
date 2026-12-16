package com.cg.lambdas;

public class Ex1 {
public static void main(String[] args) {
    postWishes(new BirthDayWishes(), "Lakshmi");
    Greetings g2=new BirthDayWishes();
    postWishes(g2, "Akshitha");
    Greetings g3=new BirthDayWishes();
    postWishes(g3, "Keerthi");

    Greetings g4= (String s)->{return  "Hi "+s+" Welcome all for Java AI Launchpad";};
    postWishes(g4, "Chennai Batch");
    Greetings g5=    s->  "Hi "+s+" Welcome all for Java AI Launchpad";
    postWishes(g5, "Chennai Batch");
    System.out.println(g5.wish("All"));

}
//post the wish in the social media 
  static void postWishes(Greetings g,String name){
       System.out.println(g.wish(name));
  }
}

interface Greetings{
    String wish(String name);
}

class BirthDayWishes implements  Greetings{
    public String wish(String name) {
        return "Hi "+name+" many many happy returns of the day !!!!!";
    }
    
}