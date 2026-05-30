package com.carlos.service.tasks;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class HelloWorldController {

    @Value("${message: Hello default}")
    private String message;


    @GetMapping("/message")
    public String getMessage() {
        return this.message;
    }
    
}
