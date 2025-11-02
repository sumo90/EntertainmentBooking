package com.entertainment.booking.controller;
import com.entertainment.booking.model.Game;
import com.entertainment.booking.model.Booking;
import com.entertainment.booking.repository.GameRepository;
import com.entertainment.booking.repository.BookingRepository;
//import java.awt.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
public class GameController {

    private final GameRepository gameRepo;
    private final BookingRepository bookingRepo;

    public GameController(GameRepository gameRepo, BookingRepository bookingRepo) {
        this.gameRepo = gameRepo;
        this.bookingRepo = bookingRepo;
    }

//    @GetMapping("/games")
//    public String listGames(Model model) {
//        model.addAttribute("games", gameRepo.findAll());
//        return "games";
//    }

    @GetMapping("/bookGame")
    public String showBookingForm(@RequestParam("gameId") Long id, Model model) {
        Game game = gameRepo.findById(id).orElse(null);
        model.addAttribute("game", game);
        model.addAttribute("booking", new Booking());
        return "game_booking_form";
    }
    @GetMapping("/games")
    public String showGames(Model model) {
        List<Game> games = gameRepo.findAll();
        model.addAttribute("games", games);
        return "games";
    }


    @PostMapping("/bookGame")
    public String bookGame(@ModelAttribute Booking booking, @RequestParam Long gameId, Model model) {
        Game game = gameRepo.findById(gameId).orElse(null);
        if (game != null) {
            booking.setGame(game);
            bookingRepo.save(booking);
            model.addAttribute("booking", booking);
            return "booking_receipt";
        }
        return "redirect:/games";
    }
}
