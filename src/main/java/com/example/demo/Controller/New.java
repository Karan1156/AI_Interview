package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class New {
    @GetMapping("/home")
    @ResponseBody
    public String homepage(){
        return "<h1>Home page route changed </h1>";
    }
    @GetMapping("/h")
    @ResponseBody
    public String Hello(){
        return "<h1>Hello karan whatsupp! </h1>";
    }
}
