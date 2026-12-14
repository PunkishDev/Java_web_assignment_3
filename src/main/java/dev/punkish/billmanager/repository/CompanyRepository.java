package dev.punkish.billmanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.punkish.billmanager.model.Company;

// TODO: The Spring Data repository for companies. See "The contract" in the brief.
public interface CompanyRepository extends JpaRepository<Company, Long>{
    List<Company> findAllByOrderByNameAsc();
}
