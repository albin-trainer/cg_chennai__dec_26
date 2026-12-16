package com.example.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.model.Order;
import com.example.model.OrderDTO;

@RestController 
public class OrderApi {

    @PostMapping ("/order")
    public Order orderProduct( @RequestBody  OrderDTO dto){
        String url="http://localhost:9001/products/"+dto.getProdId();
        //Communicate with another micro-service
        RestTemplate template= new RestTemplate();
        Order order=  template.getForObject(url, Order.class);
        return  order;
    }
   @Autowired 
    private RestTemplate template;
    @PostMapping ("/loadbal/order")
    public Order orderProductLoadBal( @RequestBody  OrderDTO dto){
        String url="http://products-service/products/"+dto.getProdId();
        //Communicate with another micro-service
        Order order=  template.getForObject(url, Order.class);
        return  order;
    }
}
