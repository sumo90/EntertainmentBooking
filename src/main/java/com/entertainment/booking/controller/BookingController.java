package com.entertainment.booking.controller;

import com.entertainment.booking.model.*;
import com.entertainment.booking.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class BookingController {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private EntertainmentRepository entertainmentRepo;

    @Autowired
    private GameRepository gameRepo; // ✅ new for games

    // ✅ Generic booking page for both movies & games
    @GetMapping("/book/{type}/{id}")
    public String showBooking(@PathVariable String type, @PathVariable Long id, Model model, HttpSession session) {
        Users user = (Users) session.getAttribute("loggedInUser");
        if (user == null) return "redirect:/login";

        if (type.equalsIgnoreCase("movie")) {
            Entertainment entertainment = entertainmentRepo.findById(id).orElse(null);
            model.addAttribute("entertainment", entertainment);
        } else if (type.equalsIgnoreCase("game")) {
            Game game = gameRepo.findById(id).orElse(null);
            model.addAttribute("game", game);
        }

        model.addAttribute("type", type);
        model.addAttribute("user", user);
        return "booking";
    }

    // ✅ Confirm booking for movie or game
    @PostMapping("/confirm-booking")
    public String confirmBooking(@RequestParam("type") String type,
                                 @RequestParam("id") Long id,
                                 @RequestParam("seats") Integer seats,
                                 HttpSession session, Model model) {

        Users loggedInUser = (Users) session.getAttribute("loggedInUser");
        if (loggedInUser == null) return "redirect:/login";

        Booking booking = new Booking();
        booking.setCustomerName(loggedInUser.getName());
        booking.setCustomerEmail(loggedInUser.getEmail());
        booking.setSeatsBooked(seats);

        if (type.equalsIgnoreCase("movie")) {
            Entertainment entertainment = entertainmentRepo.findById(id).orElse(null);
            if (entertainment == null) return "redirect:/";
            if (seats > entertainment.getAvailableSeats()) {
                model.addAttribute("error", "Not enough seats available!");
                model.addAttribute("entertainment", entertainment);
                return "booking";
            }
            entertainment.setAvailableSeats(entertainment.getAvailableSeats() - seats);
            entertainmentRepo.save(entertainment);
            booking.setEntertainment(entertainment);
        } else if (type.equalsIgnoreCase("game")) {
            Game game = gameRepo.findById(id).orElse(null);
            if (game == null) return "redirect:/";
            if (seats > game.getAvailableSeats()) {
                model.addAttribute("error", "Not enough seats available!");
                model.addAttribute("game", game);
                return "booking";
            }
            game.setAvailableSeats(game.getAvailableSeats() - seats);
            gameRepo.save(game);
            booking.setGame(game);
        }

        bookingRepo.save(booking);

        model.addAttribute("message", "Booking confirmed for " + seats + " seats!");
        model.addAttribute("booking", booking);
        return "confirmation";
    }

    // ✅ My Bookings (works same)
    @GetMapping("/mybookings")
    public String myBookings(Model model, HttpSession session) {
        // Get the currently logged-in user's email
        Users user = (Users) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login"; // not logged in
        }

        List<Booking> bookings = bookingRepo.findByCustomerEmail(user.getEmail());
        model.addAttribute("bookings", bookings);
        return "mybookings";
    }

}
