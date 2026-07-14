package com.example.SpringBootCore;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("payment-properties")
public class PaymentProperties {//read
//    @Value("${paymentGateway.type.cardPayment}")
    private String type;
    private int reTryCount;
    private  boolean isEnable;
    private int timeout;


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getReTryCount() {
        return reTryCount;
    }

    public void setReTryCount(int reTryCount) {
        this.reTryCount = reTryCount;
    }

    public boolean isEnable() {
        return isEnable;
    }

    public void setEnable(boolean enable) {
        isEnable = enable;
    }

    public int getTimeout() {
        return timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

    public  void print(){
        System.out.println(getType());
        System.out.println( getReTryCount());
        System.out.println( getTimeout());
        System.out.println( isEnable());
    }


}
