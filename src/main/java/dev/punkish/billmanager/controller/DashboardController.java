package dev.punkish.billmanager.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import dev.punkish.billmanager.model.Bill;
import dev.punkish.billmanager.repository.BillRepository;
import dev.punkish.billmanager.service.BillCalculator;

// TODO: The dashboard page (GET /). See "Pages and URLs" in the brief.
@Controller 
public class DashboardController {
    private BillRepository billRepo;

    public DashboardController(BillRepository billRepo) {
        this.billRepo = billRepo;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        List<Bill> bills = billRepo.findByPaidOrderByDueDateAsc(false);
        BigDecimal totalUnpaid = BillCalculator.totalUnpaid(bills);
        int overdueCount = BillCalculator.countPastDue(bills, LocalDate.now());

        model.addAttribute("bills", bills);
        model.addAttribute("totalUnpaid", totalUnpaid);
        model.addAttribute("overdueCount", overdueCount);

        return "dashboard";
    }
}
