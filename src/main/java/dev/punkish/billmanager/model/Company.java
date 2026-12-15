package dev.punkish.billmanager.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// TODO: The Company entity. See "The contract" in the brief for its fields and methods.
@Entity
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max=100, message = "Name cannot exceed 100 characters")
    private String name;

    @Size(max=50, message = "Account number cannot exceed 50 characters")
    private String accountNumber;

    //Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getAccountNumber() { return accountNumber; }
    
    //Setters
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String toString() {
        return "id: " + id + ", name: " + name + ", accountNumber: " + accountNumber;
    }
}
