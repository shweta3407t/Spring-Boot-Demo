package com.example.SpringBootCore;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class OutputRunner implements ApplicationRunner {

    private PaymentProperties paymentProperties;

    OutputRunner(PaymentProperties p){
        this.paymentProperties=p;
    }


    @Override
    public void run(ApplicationArguments args) throws Exception {
         paymentProperties.print();
    }
}
