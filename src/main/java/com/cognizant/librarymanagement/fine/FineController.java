package com.cognizant.librarymanagement.fine;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/fine")
public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    @GetMapping
    public String dashboard() {
        return "fine/fine-dashboard";
    }

    @GetMapping("/calculate")
    public String calculatePage(Model model) {
        model.addAttribute("fineRecord", new FineRecord());
        return "fine/calculate-fine";
    }

    @PostMapping("/calculate")
    public String calculateFine(@ModelAttribute FineRecord fineRecord) {
        fineService.calculateFine(fineRecord);
        return "redirect:/fine";
    }

    @GetMapping("/pay")
    public String payPage() {
        return "fine/pay-fine";
    }

    @PostMapping("/pay")
    public String payFine(@RequestParam Integer fineId) {
        fineService.payFine(fineId);
        return "redirect:/fine";
    }

    @GetMapping("/details")
    public String detailsPage() {
        return "fine/fine-details";
    }

    @PostMapping("/details")
    public String fineDetails(@RequestParam Integer fineId, Model model) {
        model.addAttribute("fine", fineService.getFineDetails(fineId));
        return "fine/fine-details";
    }
}
