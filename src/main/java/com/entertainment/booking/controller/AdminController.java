package com.entertainment.booking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.entertainment.booking.model.Entertainment;
import com.entertainment.booking.repository.EntertainmentRepository;
import com.entertainment.booking.repository.BookingRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final EntertainmentRepository entertainmentRepo;
    private final BookingRepository bookingRepo;

    public AdminController(EntertainmentRepository entertainmentRepo, BookingRepository bookingRepo) {
        this.entertainmentRepo = entertainmentRepo;
        this.bookingRepo = bookingRepo;
    }

    // 🏠 Admin Dashboard (single endpoint for all)
    @GetMapping
    public String adminHome(Model model) {
        model.addAttribute("movies", entertainmentRepo.findByCategory("Movie"));
        model.addAttribute("games", entertainmentRepo.findByCategory("Game"));
        model.addAttribute("bookings", bookingRepo.findAll());
        return "admin";
    }

    // ✅ Optional alias (redirect /admin/dashboard → /admin)
    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "redirect:/admin";
    }

    // ➕ Add Movie
    @PostMapping("/addMovie")
    public String addMovie(@ModelAttribute Entertainment movie) {
        movie.setCategory("Movie");
        entertainmentRepo.save(movie);
        return "redirect:/admin";
    }

    // ➕ Add Game
    @PostMapping("/addGame")
    public String addGame(@ModelAttribute Entertainment game) {
        game.setCategory("Game");
        entertainmentRepo.save(game);
        return "redirect:/admin";
    }
    // ❌ Delete (Movie or Game)
    @GetMapping("/delete/{id}")
    public String deleteShow(@PathVariable Long id) {
        entertainmentRepo.deleteById(id);
        return "redirect:/admin";
    }
}
