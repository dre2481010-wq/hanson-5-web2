package com.example.spring_mvc_lab.AboutControler;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {
    @GetMapping("/products")
    public String product (){
        return "products";
    }
}
