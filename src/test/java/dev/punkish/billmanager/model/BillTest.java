package dev.punkish.billmanager.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// TODO: when you start on these tests, remove the // from every line of this file
// (in IntelliJ: select everything, then press Ctrl+/ on Windows or Cmd+/ on a Mac).
// Then add the imports, the annotations and the code. Keep every test name exactly as it is:
// the marker looks for these names. You may add helper methods and fields.

/** Unit tests for Bill's past-due rule. Plain Java: no Spring, no database. */
class BillTest {

    private Bill bill;
    private LocalDate baseDate;

    @BeforeEach
    void setUp() {
        bill = new Bill();
        baseDate = LocalDate.now();
    }

    @Test
    void isPastDueWhenDueDateIsBeforeToday() {
        bill.setDueDate(baseDate.minusDays(2));

        assertTrue(bill.isPastDueOn(baseDate));
    }

    @Test
    void isNotPastDueWhenDueToday() {
        bill.setDueDate(baseDate);

        assertFalse(bill.isPastDueOn(baseDate));
    }

    @Test
    void isNotPastDueWhenDueDateIsAfterToday() {
        bill.setDueDate(baseDate.plusDays(2));

        assertFalse(bill.isPastDueOn(baseDate));
    }

    @Test
    void isNotPastDueWhenPaidEvenIfDueDateHasPassed() {
        bill.setDueDate(baseDate.minusDays(2));
        bill.setPaid(true);

        assertFalse(bill.isPastDueOn(baseDate));
    }

    @Test
    void newBillIsNotPaid() {
        assertFalse(bill.isPaid());
    }

    @Test
    void isPastDueChecksAgainstTodaysDate() {
        bill.setDueDate(LocalDate.now());

        assertFalse(bill.isPastDue()); //Returns false when its the same day

        bill.setDueDate(bill.getDueDate().minusDays(1));

        assertTrue(bill.isPastDue()); //One day back should now return true
    }
}
