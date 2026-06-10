package com.expensetracker.expensetracker.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.expensetracker.expensetracker.entity.User;
import com.expensetracker.expensetracker.repository.UserRepository;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;
    @GetMapping("/")
public String homePage() {

    return "home";
}
   
    @GetMapping("/register")
    public String registerPage(Model model) {

        model.addAttribute("user", new User());

        return "register";
    }
    

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {

        userRepository.save(user);

        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {

        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            Model model) {

        User user = userRepository.findByEmail(email);

        if(user != null && user.getPassword().equals(password)) {

            return "redirect:/dashboard";
        }

        model.addAttribute("error", "Invalid Email or Password");

        return "login";
    }
}