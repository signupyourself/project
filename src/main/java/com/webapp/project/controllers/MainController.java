package com.webapp.project.controllers;

import com.webapp.project.models.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MainController {

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("user", new User());
        return "home";
    }

    @PostMapping("/welcome")
    @ResponseBody
    public User welcome(@ModelAttribute("user") User user){
        return user;
    }
}