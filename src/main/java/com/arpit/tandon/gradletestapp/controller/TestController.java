package com.arpit.tandon.gradletestapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/hello")
    public String welcome(){
        return "Welcome to my page !!!!";
    }

}
