package dev.punkish.billmanager.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import dev.punkish.billmanager.model.Bill;
import dev.punkish.billmanager.repository.BillRepository;

// TODO: when you start on these tests, remove the // from every line of this file
// (in IntelliJ: select everything, then press Ctrl+/ on Windows or Cmd+/ on a Mac).
// Then add the imports, the annotations and the code. Keep every test name exactly as it is:
// the marker looks for these names. You may add helper methods and fields.

/** MockMvc tests for the dashboard. There's no database: the repository is a Mockito mock. */
@WebMvcTest(DashboardController.class)
class DashboardControllerTest {

    @Autowired MockMvc mockMvc;
    @MockitoBean BillRepository billRepository;

    @Test
    void dashboardShowsUnpaidBills() throws Exception {
        List<Bill> expectedBills = billRepository.findByPaidFalseOrderByDueDateAsc();
        mockMvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(view().name("dashboard"))
            .andExpect(model().attribute("bills", expectedBills));
    }

    void dashboardShowsTotalUnpaidAndOverdueCount() throws Exception {
        mockMvc.perform(get("/"))
            .andExpect(model().attribute("totalUnpaid", 638.77))
            .andExpect(model().attribute("overdueCount", 2));
    }

    // void dashboardMarksOverdueBillsInRed() throws Exception {
    // }

    // void dashboardDoesNotMarkBillsThatAreNotOverdue() throws Exception {
    // }
}
