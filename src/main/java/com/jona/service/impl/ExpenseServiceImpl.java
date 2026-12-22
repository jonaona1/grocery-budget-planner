package com.jona.service.impl;

import org.springframework.transaction.annotation.Transactional;
import com.jona.dto.ExpenseRequestDTO;
import com.jona.dto.ExpenseResponseDTO;
import com.jona.entity.*;
import com.jona.repository.*;
import com.jona.service.ExpenseService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;
    private final StoreRepository storeRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository,
                              BudgetRepository budgetRepository,
                              CategoryRepository categoryRepository,
                              StoreRepository storeRepository) {
        this.expenseRepository = expenseRepository;
        this.budgetRepository = budgetRepository;
        this.categoryRepository = categoryRepository;
        this.storeRepository = storeRepository;
    }

    private ExpenseResponseDTO toDTO(Expense expense) {
        ExpenseResponseDTO dto = new ExpenseResponseDTO();
        dto.setId(expense.getId());
        dto.setTitle(expense.getTitle());
        dto.setAmount(expense.getAmount());
        dto.setDate(expense.getDate());
        if (expense.getCategory() != null) {
            dto.setCategoryName(expense.getCategory().getName());
        }
        if (expense.getStore() != null) {
            dto.setStoreName(expense.getStore().getName());
        }
        if (expense.getBudget() != null) {
            dto.setBudgetName(expense.getBudget().getName());
        }
        return dto;
    }

    @Override
    @Transactional
    public ExpenseResponseDTO addExpense(Long budgetId, ExpenseRequestDTO request) {
        Budget budget = budgetRepository.findById(budgetId)
                .orElseThrow(() -> new RuntimeException("Budget not found"));

        Expense expense = new Expense();
        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setDate(request.getDate());
        expense.setBudget(budget);

        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            expense.setCategory(category);
        }

        if (request.getStoreId() != null) {
            Store store = storeRepository.findById(request.getStoreId())
                    .orElseThrow(() -> new RuntimeException("Store not found"));
            expense.setStore(store);
        }

        Expense saved = expenseRepository.save(expense);

        BigDecimal currentSpent = budget.getSpentAmount();
        if (currentSpent == null) currentSpent = BigDecimal.ZERO;
        budget.setSpentAmount(currentSpent.add(request.getAmount()));
        budgetRepository.save(budget);

        return toDTO(saved);
    }

    @Override
    public List<ExpenseResponseDTO> getAllExpenses() {
        return expenseRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseResponseDTO> getExpensesByBudget(Long budgetId) {
        return expenseRepository.findByBudgetId(budgetId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseResponseDTO> getExpensesByCategory(Long categoryId) {
        return expenseRepository.findByCategoryId(categoryId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseResponseDTO> getExpensesByDateRange(LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findByDateBetween(startDate, endDate)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseResponseDTO> getExpensesByAmountRange(BigDecimal min, BigDecimal max) {
        return expenseRepository.findByAmountBetween(min, max)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseResponseDTO> searchExpenses(String keyword) {
        return expenseRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseResponseDTO> getExpensesByBudgetAndDateRange(Long budgetId, LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findByBudgetAndDateRange(budgetId, startDate, endDate)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteExpense(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        // Give the money back to the budget before removing the expense
        Budget budget = expense.getBudget();
        if (budget != null && budget.getSpentAmount() != null) {
            budget.setSpentAmount(budget.getSpentAmount().subtract(expense.getAmount()));
            budgetRepository.save(budget);
        }

        expenseRepository.delete(expense);
    }
}