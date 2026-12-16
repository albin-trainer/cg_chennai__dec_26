package com.beans;

public class AccountServiceImpl implements AccountService {
private  AccountRepo accRepo;
public  AccountServiceImpl(){
    System.out.println("Acc service constructor");
}
//create setter
 public void setAccRepo(AccountRepo accRepo) {
    System.out.println("setter");
        this.accRepo = accRepo;
    }
    public String creditService(float amt) {
       return  accRepo.credit(amt);
    }

   

}
