package com.jona;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jona.controller.BudgetController;
import com.jona.dto.BudgetRequestDTO;
import com.jona.dto.BudgetResponseDTO;
import com.jona.service.BudgetService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BudgetController.class)
public class BudgetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BudgetService budgetService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCreateBudget() throws Exception {
        BudgetRequestDTO request = new BudgetRequestDTO();
        request.setName("Test Budget");
        request.setTotalAmount(BigDecimal.valueOf(500));

        BudgetResponseDTO response = new BudgetResponseDTO();
        response.setId(1L);
        response.setName("Test Budget");
        response.setTotalAmount(BigDecimal.valueOf(500));
        response.setSpentAmount(BigDecimal.ZERO);
        response.setRemainingAmount(BigDecimal.valueOf(500));

        when(budgetService.createBudget(any(BudgetRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/budgets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Test Budget"))
                .andExpect(jsonPath("$.totalAmount").value(500));
    }

    @Test
    public void testGetAllBudgets() throws Exception {
        BudgetResponseDTO response = new BudgetResponseDTO();
        response.setId(1L);
        response.setName("Test Budget");
        response.setTotalAmount(BigDecimal.valueOf(500));
        response.setSpentAmount(BigDecimal.ZERO);
        response.setRemainingAmount(BigDecimal.valueOf(500));

        when(budgetService.getAllBudgets()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/budgets")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Test Budget"));
    }
}