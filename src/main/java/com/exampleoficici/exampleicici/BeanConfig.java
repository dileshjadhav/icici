package com.exampleoficici.exampleicici;

import java.time.LocalDate;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    
    @Bean
      String GoodMorning(){
        System.out.println("this is morning messages");
        return "hello bhai";

    }
    
    @Bean
    LocalDate createdate(){
        System.out.println("this is created date");
        return LocalDate.now();
    }


    
}
