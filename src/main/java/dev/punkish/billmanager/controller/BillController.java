package dev.punkish.billmanager.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import dev.punkish.billmanager.model.Bill;
import dev.punkish.billmanager.model.Company;
import dev.punkish.billmanager.repository.BillRepository;
import dev.punkish.billmanager.repository.CompanyRepository;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


// TODO: Adding, editing, deleting and paying bills. See "Pages and URLs" in the brief.
@Controller
public class BillController {
    private BillRepository billRepo;
    private CompanyRepository companyRepo;

    public BillController(BillRepository billRepo, CompanyRepository companyRepo) {
        this.billRepo = billRepo;
        this.companyRepo = companyRepo;
    }

    @GetMapping("/companies/{companyId}/bills/new")
    public String newBill(@PathVariable Long companyId, Model model) {
        Optional<Company> company = companyRepo.findById(companyId);
        if (company.isEmpty()) {
            return "redirect:/companies";
        }

        model.addAttribute("company", company.get());
        model.addAttribute("bill", new Bill());

        return "bill-form";
    }

    @PostMapping("/companies/{companyId}/bills")
    public String save(@PathVariable Long companyId, @ModelAttribute @Valid Bill bill, BindingResult result, Model model) {
        Optional<Company> company = companyRepo.findById(companyId);

        if (company.isEmpty()) {
            return "redirect:/companies";
        }

        if (result.hasErrors()) {
            model.addAttribute("company", company.get());
            model.addAttribute("bill", bill);

            return "bill-form";
        }

        bill.setCompany(company.get());

        billRepo.save(bill);

        return "redirect:/companies/" + companyId;
    }
    
    
}
