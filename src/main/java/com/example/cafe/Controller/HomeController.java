package com.example.cafe.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/Void_Cafe/main")
    public String MainMenu(){ return "Main";}
}
