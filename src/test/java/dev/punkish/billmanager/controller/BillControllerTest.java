// package dev.punkish.billmanager.controller;

// import org.junit.jupiter.api.Test;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
// import org.springframework.test.context.bean.override.mockito.MockitoBean;
// import org.springframework.test.web.servlet.MockMvc;

// import dev.punkish.billmanager.model.Company;
// import dev.punkish.billmanager.repository.BillRepository;
// import dev.punkish.billmanager.repository.CompanyRepository;

// import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
// import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// import java.util.Optional;

// // TODO: when you start on these tests, remove the // from every line of this file
// // (in IntelliJ: select everything, then press Ctrl+/ on Windows or Cmd+/ on a Mac).
// // Then add the imports, the annotations and the code. Keep every test name exactly as it is:
// // the marker looks for these names. You may add helper methods and fields.

// /** MockMvc tests for adding, editing, deleting and paying bills. The repositories are Mockito mocks. */
// @WebMvcTest(BillController.class)
// class BillControllerTest {

//     @Autowired MockMvc mockMvc;
//     @MockitoBean BillRepository billRepository;
//     @MockitoBean CompanyRepository companyRepository;

//     // @Test
//     // void newBillFormShowsTheCompany() throws Exception {
//     //     mockMvc.perform(get("/companies/1/bills/new"))
//     //         .andExpect(view().name("bill-form"))
//     //         .andExpect(model().attribute("company", 0));
//     // }

//     // void createBillSavesItForTheCompanyAndRedirects() throws Exception {
//     // }

//     // void createBillWithMissingAmountShowsTheFormAgain() throws Exception {
//     // }

//     // void createBillWithZeroAmountShowsTheFormAgain() throws Exception {
//     // }

//     // void editBillFormShowsCurrentValues() throws Exception {
//     // }

//     // void updateBillSavesChangesAndRedirectsToTheCompany() throws Exception {
//     // }

//     // void deleteBillRemovesItAndRedirectsToTheCompany() throws Exception {
//     // }

//     // void markPaidSavesTheBillAsPaidAndRedirectsToTheDashboard() throws Exception {
//     // }

//     // void markPaidReturns404ForUnknownBill() throws Exception {
//     // }
// }
