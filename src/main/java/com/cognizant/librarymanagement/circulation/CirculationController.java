package com.cognizant.librarymanagement.circulation;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/circulation")
public class CirculationController {

    private final CirculationService circulationService;

    public CirculationController(CirculationService circulationService) {
        this.circulationService = circulationService;
    }

    @GetMapping
    public String dashboard() {
        return "barrow/circulation-dashboard";
    }

    @GetMapping("/borrow")
    public String borrowPage(Model model) {
        model.addAttribute("borrowRecord", new BorrowRecord());
        return "barrow/borrow-book";
    }

    @PostMapping("/borrow")
    public String borrowBook(@ModelAttribute BorrowRecord record) {
        circulationService.borrowBook(record);
        return "redirect:/circulation";
    }

    @GetMapping("/return")
    public String returnPage() {
        return "barrow/return-book";
    }

    @PostMapping("/return")
    public String returnBook(@RequestParam Integer borrowId) {
        circulationService.returnBook(borrowId);
        return "redirect:/circulation";
    }

    @GetMapping("/history")
    public String historyPage() {
        return "barrow/borrow-history";
    }

    @PostMapping("/history")
    public String history(@RequestParam Integer memberId, Model model) {
        model.addAttribute("history", circulationService.getBorrowHistory(memberId));
        return "barrow/borrow-history";
    }
}
