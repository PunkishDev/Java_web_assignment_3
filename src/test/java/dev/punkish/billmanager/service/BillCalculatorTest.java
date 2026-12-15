package dev.punkish.billmanager.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import dev.punkish.billmanager.model.Bill;
import dev.punkish.billmanager.repository.BillRepository;

// TODO: when you start on these tests, remove the // from every line of this file
// (in IntelliJ: select everything, then press Ctrl+/ on Windows or Cmd+/ on a Mac).
// Then add the imports, the annotations and the code. Keep every test name exactly as it is:
// the marker looks for these names. You may add helper methods and fields.

/** Unit tests for the dashboard's totals. Plain Java: no Spring, no database. */
class BillCalculatorTest {

    List<Bill> bills;

    @BeforeEach
    void setUp() {
        bills = new ArrayList<>();

        Bill bill = new Bill();
        bill.setAmount(BigDecimal.valueOf(10.0));
        bill.setDueDate(LocalDate.now().plusDays(2));

        bills.add(bill);

        bill = new Bill();
        bill.setAmount(BigDecimal.valueOf(10.0));
        bill.setDueDate(LocalDate.now().minusDays(2));

        bills.add(bill);

        bill = new Bill();
        bill.setAmount(BigDecimal.valueOf(10.0));
        bill.setDueDate(LocalDate.now().minusDays(2));

        bills.add(bill);

        bill = new Bill();
        bill.setAmount(BigDecimal.valueOf(10.0));
        bill.setPaid(true);
        bill.setDueDate(LocalDate.now());

        bills.add(bill);
    }

    @Test
    void totalUnpaidIsZeroForNoBills() {
        List<Bill> empty = new ArrayList<>();
        BigDecimal total = BillCalculator.totalUnpaid(empty);
        assertEquals(total.doubleValue(), 0.0);
    }

    @Test
    void totalUnpaidAddsUpUnpaidBills() {
        BigDecimal total = BillCalculator.totalUnpaid(bills);
        assertEquals(30L, total.longValue());
    }

    @Test
    void totalUnpaidSkipsPaidBills() {
        BigDecimal total = BillCalculator.totalUnpaid(bills);
        assertNotEquals(40L, total.longValue());
    }

    @Test
    void countPastDueIsZeroForNoBills() {
        List<Bill> empty = new ArrayList<>();
        int count = BillCalculator.countPastDue(empty, LocalDate.now());
        assertEquals(0, count);
    }

    @Test
    void countPastDueCountsOnlyUnpaidBillsBeforeToday() {
        int count = BillCalculator.countPastDue(bills, LocalDate.now());
        assertEquals(2, count);
    }

    @Test
    void countPastDueSkipsBillsDueToday() {
        int count = BillCalculator.countPastDue(bills, LocalDate.now());
        assertNotEquals(3, count);
    }
}
