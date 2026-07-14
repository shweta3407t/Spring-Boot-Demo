package com.example.SpringBootCore;

import org.springframework.stereotype.Component;

@Component

public class PaymentGateway {//constructor injection

     private PaymentProperties paymentProperties;

     public  PaymentGateway (PaymentProperties p){
         this.paymentProperties=p;
     }

     public String getType(){
         return  paymentProperties.getType();
     }

    public int getReTryCount(){
        return  paymentProperties.getReTryCount();
    }

    public boolean getIsEnable(){
        return  paymentProperties.isEnable();
    }

    public int getTimeOut(){
        return  paymentProperties.getTimeout();
    }
}
