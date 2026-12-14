package dev.punkish.billmanager.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import dev.punkish.billmanager.model.Bill;

// TODO: The dashboard's totals: totalUnpaid and countPastDue. See "The contract" in the brief.
public class BillCalculator {
    public static BigDecimal totalUnpaid(List<Bill> bills) {
        if (bills.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal totalUnpaid = new BigDecimal(0.0);
        for (Bill b : bills) {
            if (b.isPaid()) {
                continue;
            }

            totalUnpaid = totalUnpaid.add(b.getAmount());
        }

        return totalUnpaid;
    }

    public static int countPastDue(List<Bill> bills, LocalDate today) {
        int pastDue = 0;
        for (Bill b : bills) {
            if (b.isPastDueOn(today)) pastDue++;
        }
        return pastDue;
    }
}
