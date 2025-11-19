package org.example.planthaven.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String index() {
        return "frontend/home/index";
    }

    @RequestMapping("/login")
    public String login() {
        return "frontend/home/login";
    }

    @RequestMapping("/signup")
    public String signup() {
        return "frontend/home/signup";
    }

    @RequestMapping("/admin")
    public String admin() {
        return "backend/admin/index";
    }
}
