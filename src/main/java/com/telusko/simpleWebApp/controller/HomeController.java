package com.telusko.simpleWebApp.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

   @RequestMapping("/")
    public String Home(){
        return "Welcome to Telusko!!";
    }

    @RequestMapping("/about")
    public String about(){
        return "Welcome to About Page!!";
    }

}
