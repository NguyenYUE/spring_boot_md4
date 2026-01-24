package com.ute.kiosk_ui.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Trang gốc
    @GetMapping("/")
    public String root() {
        return "forward:/index.html";
    }

    // TẤT CẢ route SPA (không chứa dấu .)
    @GetMapping("/{path:[^\\.]*}")
    public String spa() {
        return "forward:/index.html";
    }
}

