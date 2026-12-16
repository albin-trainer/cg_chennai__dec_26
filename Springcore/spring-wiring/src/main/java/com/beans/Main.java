package com.beans;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        //initialie the spring container
        ApplicationContext ctx= 
        new ClassPathXmlApplicationContext("beans.xml");
        AccountService service=(AccountService) ctx.getBean("service");
        System.out.println(service.creditService(1000));
    }
}