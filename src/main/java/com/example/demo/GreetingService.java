package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service 
public class GreetingService {
    private String greeting;

    public GreetingService(@Value("${app.greeting:Hello}") String greeting){
        this.greeting = greeting;

    }

    public String welcome(String name){
        return greeting + "   >>>   " + name; 
    }

}
