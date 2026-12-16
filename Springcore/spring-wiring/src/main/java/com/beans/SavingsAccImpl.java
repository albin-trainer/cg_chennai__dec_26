package com.beans;

public class SavingsAccImpl  implements  AccountRepo{
public  SavingsAccImpl(){
    System.out.println("Savings Acc constructor");
}
    @Override
    public String credit(float amt) {
        return "The amt of "+amt+" credited in ur savinngs account";
    }

}
