package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component 
public class StartupRunner implements CommandLineRunner {


    private final GreetingService greetingService;

    public StartupRunner(GreetingService GreetingService){
        this.greetingService = GreetingService;
    }

    @Override
    public void run(String... args) throws Exception {
        
        System.out.print(">>>" + greetingService.welcome("Maahyar, welcome to Spring.io Learning Course"));
        
    }
    
}
