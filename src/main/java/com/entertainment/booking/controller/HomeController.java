package com.entertainment.booking.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.entertainment.booking.repository.EntertainmentRepository;
import com.entertainment.booking.repository.GameRepository;

@Controller
public class HomeController {

    @Autowired
    private EntertainmentRepository entertainmentRepository;

    @Autowired
    private GameRepository gameRepository;

    @GetMapping("/home")
    public String homePage(Model model, HttpSession session) {
        Object loggedInUser = session.getAttribute("loggedInUser");
        model.addAttribute("loggedInUser", loggedInUser);
        model.addAttribute("movies", entertainmentRepository.findAll());
        model.addAttribute("games", gameRepository.findAll());
        return "index";
    }
}
