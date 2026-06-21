package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody; // optional, if you return a response



@Controller
public class HelloController {
    @GetMapping("/")
    @ResponseBody
    public String home() {
       return "<h1>Aditi make your commits with me </h1>";
    }
}
