package dev.punkish.billmanager.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;

import dev.punkish.billmanager.model.Bill;
import dev.punkish.billmanager.model.Company;
import dev.punkish.billmanager.repository.BillRepository;
import dev.punkish.billmanager.repository.CompanyRepository;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


// TODO: The company pages: list, add, view and edit. See "Pages and URLs" in the brief.
@Controller
public class CompanyController {
    private BillRepository billRepo;
    private CompanyRepository companyRepo;

    public CompanyController(BillRepository billRepo, CompanyRepository companyRepo) {
        this.billRepo = billRepo;
        this.companyRepo = companyRepo;
    }

    @GetMapping("/companies")
    public String companies(Model model) {
        List<Company> companies = companyRepo.findAllByOrderByNameAsc();
        model.addAttribute("companies", companies);

        return "companies";
    }

    @PostMapping("/companies")
    public String save(@ModelAttribute @Valid Company company, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("company", company);
            return "company-form";
        }

        companyRepo.save(company);
        
        return "redirect:/companies/" + company.getId();
    }

    @GetMapping("/companies/new")
    public String add(Model model) {
        model.addAttribute("company", new Company());

        return "company-form";
    }

    @GetMapping("/companies/{id}")
    public String company(@PathVariable Long id, Model model) {
        Optional<Company> company = companyRepo.findById(id);
        List<Bill> bills = billRepo.findByCompanyIdOrderByDueDateAsc(id);

        if (company.isEmpty()) {
            return "redirect:/companies";
        }

        model.addAttribute("company", company.get());
        model.addAttribute("bills", bills);

        return "company";
    }

    @GetMapping("/companies/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        Optional<Company> company = companyRepo.findById(id);

        if (company.isEmpty()) {
            return "redirect:/companies";
        }

        model.addAttribute("company", company.get());

        return "company-form";
    }

    @PostMapping("/companies/{id}")
    public String update(@PathVariable Long id, @ModelAttribute @Valid Company company, BindingResult result, Model model) {
        Optional<Company> existing = companyRepo.findById(id);
        if (existing.isEmpty()) {
            return "redirect:/companies";
        }

        if (result.hasErrors()) {
            model.addAttribute("company", company);
            return "company-form";
        }

        companyRepo.save(company);

        return "redirect:/companies/" + company.getId();
    } 
    
}
