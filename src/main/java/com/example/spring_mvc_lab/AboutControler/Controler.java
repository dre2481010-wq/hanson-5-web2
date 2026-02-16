package com.example.spring_mvc_lab.AboutControler;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Controler {
    @GetMapping("/about")
    public String about(Model model){
        model.addAttribute("textHello", "hello nama saya andreas dari model attribute");
        return "about";
    }
}
