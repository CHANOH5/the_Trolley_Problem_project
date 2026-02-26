package com.example.trolleyproblem.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "forward:/index.html";
    }

    @GetMapping("/onboarding")
    public String onboarding() {
        return "forward:/onboarding.html";
    }

    @GetMapping("/q/{id}")
    public String question() {
        return "forward:/index.html";
    }

    @GetMapping("/summary")
    public String summary() {
        return "forward:/summary.html";
    }
}
