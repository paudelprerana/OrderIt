package com.example.demo.controller.v1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/home")
    public String home(){
        return "Hello welcome to Home page";
    }

    @GetMapping("/welcome")
    public  String welcome(){
        return "Hello Welcome here";
    }
}
