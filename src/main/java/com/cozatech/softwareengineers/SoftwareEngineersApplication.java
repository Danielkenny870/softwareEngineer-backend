package com.cozatech.softwareengineers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SoftwareEngineersApplication {

    static void main(String[] args) {
        SpringApplication.run(SoftwareEngineersApplication.class, args);

    }
      //let's write a program to print this is a software engineer
    //exposing it to the endpoint
   @GetMapping
    public final String world(){

        return "We are just getting started";

    }
}
