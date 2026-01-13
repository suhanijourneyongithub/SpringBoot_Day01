package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @GetMapping("/")  //ye line ye bta rhi h konse url par ye code run krega
    public String greetings(){
        return "this is my first class";
    }
    @GetMapping("/home")
    public String homepage(){
        return "this is home page";
    }
    @GetMapping("/about")
    public String about(){
        return "this is about page";
    }
}
