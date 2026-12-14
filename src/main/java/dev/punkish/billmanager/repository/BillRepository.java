package dev.punkish.billmanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.punkish.billmanager.model.Bill;

// TODO: The Spring Data repository for bills. See "The contract" in the brief.
public interface BillRepository extends JpaRepository<Bill, Long>{
    List<Bill> findByPaidOrderByDueDateAsc(Boolean paid);
    List<Bill> findByCompanyIdOrderByDueDateAsc(Long companyId);
}
