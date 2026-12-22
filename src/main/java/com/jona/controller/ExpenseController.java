package com.jona.controller;

import com.jona.dto.ExpenseRequestDTO;
import com.jona.dto.ExpenseResponseDTO;
import com.jona.service.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping("/{budgetId}")
    public ResponseEntity<ExpenseResponseDTO> addExpense(@PathVariable Long budgetId,
                                                         @Valid @RequestBody ExpenseRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(expenseService.addExpense(budgetId, request));
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> getAllExpenses() {
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }

    @GetMapping("/budget/{budgetId}")
    public ResponseEntity<List<ExpenseResponseDTO>> getByBudget(@PathVariable Long budgetId) {
        return ResponseEntity.ok(expenseService.getExpensesByBudget(budgetId));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ExpenseResponseDTO>> getByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(expenseService.getExpensesByCategory(categoryId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ExpenseResponseDTO>> search(@RequestParam String keyword) {
        return ResponseEntity.ok(expenseService.searchExpenses(keyword));
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<ExpenseResponseDTO>> getByDateRange(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(expenseService.getExpensesByDateRange(startDate, endDate));
    }

    @GetMapping("/amount-range")
    public ResponseEntity<List<ExpenseResponseDTO>> getByAmountRange(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        return ResponseEntity.ok(expenseService.getExpensesByAmountRange(min, max));
    }

    @GetMapping("/budget/{budgetId}/date-range")
    public ResponseEntity<List<ExpenseResponseDTO>> getByBudgetAndDateRange(
            @PathVariable Long budgetId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(expenseService.getExpensesByBudgetAndDateRange(budgetId, startDate, endDate));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}