package dev.punkish.billmanager.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// TODO: The Bill entity, including isPastDue() and isPastDueOn(LocalDate). See "The contract" in the brief.
@Entity
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100, message = "Description cannot exceed 100 characters")
    private String description;

    @NotNull
    @DecimalMin(value="0.01")
    @Digits(fraction = 2, integer = 9)
    private BigDecimal amount;

    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dueDate;

    private Boolean paid = false;

    @ManyToOne(optional = false)
    private Company company;

    public Bill() {}

    //Getters
    public Long getId() { return id; }
    public String getDescription() { return description; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getDueDate() { return dueDate; }
    public Boolean isPaid() { return paid; }
    public Company getCompany() { return company; }
    
    //Setters
    public void setId(Long id) { this.id = id; }
    public void setDescription(String description) { this.description = description; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public void setPaid(Boolean paid) { this.paid = paid; }
    public void setCompany(Company company) { this.company = company; }

    public Boolean isPastDueOn(LocalDate today) {
        if (dueDate == null) {
            return false;
        }
        
        if (dueDate.isBefore(today) && !paid) {
            return true;
        }

        return false;
    }

    public Boolean isPastDue() {
        return isPastDueOn(LocalDate.now());
    }
}
