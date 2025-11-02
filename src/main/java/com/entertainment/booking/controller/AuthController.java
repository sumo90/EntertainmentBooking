package com.entertainment.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import com.entertainment.booking.model.Users;
import com.entertainment.booking.repository.UsersRepository;

@Controller
public class AuthController {

    @Autowired
    private UsersRepository usersRepository;

    // ✅ Show login page
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // ✅ Handle login form
    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            HttpSession session,
                            Model model) {
        Users user = usersRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("loggedInUser", user);

            // ✅ If admin, redirect to admin dashboard
            if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                return "redirect:/admin/dashboard";
            } else {
                return "redirect:/home";
            }
        } else {
            model.addAttribute("error", "Invalid email or password!");
            return "login";
        }
    }

    // ✅ Show register page
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new Users());
        return "register";
    }

    // ✅ Handle registration
    @PostMapping("/register")
    public String registerUser(@ModelAttribute Users user, Model model) {
        Users existing = usersRepository.findByEmail(user.getEmail());

        if (existing != null) {
            model.addAttribute("error", "Email already registered!");
            return "register";
        }

        usersRepository.save(user);
        model.addAttribute("success", "Registered successfully. Please login.");
        return "login";
    }

    // ✅ Logout and clear session
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // clear everything
        return "redirect:/login";
    }
}
