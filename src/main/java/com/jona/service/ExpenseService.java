package com.jona.service;

import com.jona.dto.ExpenseRequestDTO;
import com.jona.dto.ExpenseResponseDTO;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseService {

    ExpenseResponseDTO addExpense(Long budgetId, ExpenseRequestDTO request);

    List<ExpenseResponseDTO> getAllExpenses();

    List<ExpenseResponseDTO> getExpensesByBudget(Long budgetId);

    List<ExpenseResponseDTO> getExpensesByCategory(Long categoryId);

    List<ExpenseResponseDTO> getExpensesByDateRange(LocalDate startDate, LocalDate endDate);

    List<ExpenseResponseDTO> getExpensesByAmountRange(BigDecimal min, BigDecimal max);

    List<ExpenseResponseDTO> searchExpenses(String keyword);

    List<ExpenseResponseDTO> getExpensesByBudgetAndDateRange(Long budgetId, LocalDate startDate, LocalDate endDate);

    void deleteExpense(Long id);
}