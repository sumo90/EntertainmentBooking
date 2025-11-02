package com.entertainment.booking.controller;

import com.entertainment.booking.repository.EntertainmentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EntertainmentController {

    private final EntertainmentRepository entertainmentRepo;

    public EntertainmentController(EntertainmentRepository entertainmentRepo) {
        this.entertainmentRepo = entertainmentRepo;
    }
    
    @GetMapping("/entertainments")
    public String listEntertainments(Model model) {
        model.addAttribute("entertainments", entertainmentRepo.findAll());
        return "entertainments";  // thymeleaf file: entertainments.html
    }
}
