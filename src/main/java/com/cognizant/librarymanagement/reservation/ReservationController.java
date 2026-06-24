package com.cognizant.librarymanagement.reservation;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservation")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public String dashboard() {
        return "reservation/reservation-dashboard";
    }

    @GetMapping("/hold")
    public String holdPage(Model model) {
        model.addAttribute("reservation", new Reservation());
        return "reservation/place-hold";
    }

    @PostMapping("/hold")
    public String placeHold(@ModelAttribute Reservation reservation) {
        reservationService.placeHold(reservation);
        return "redirect:/reservation";
    }

    @GetMapping("/cancel")
    public String cancelPage() {
        return "reservation/cancel-hold";
    }

    @PostMapping("/cancel")
    public String cancelHold(@RequestParam Integer reservationId) {
        reservationService.cancelHold(reservationId);
        return "redirect:/reservation";
    }

    @GetMapping("/queue")
    public String queuePage() {
        return "reservation/hold-queue";
    }

    @PostMapping("/queue")
    public String queue(@RequestParam Integer bookId, Model model) {
        model.addAttribute("queue", reservationService.getHoldQueue(bookId));
        return "reservation/hold-queue";
    }
}
