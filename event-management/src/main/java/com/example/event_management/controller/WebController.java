package com.example.event_management.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller  // Note: @Controller NOT @RestController
public class WebController {

    @GetMapping("/")
    public String showHomePage() {
        return "index"; // This will return index.html from templates folder
    }
}