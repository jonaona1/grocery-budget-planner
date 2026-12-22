package com.jona.repository;

import com.jona.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByBudgetId(Long budgetId);

    List<Expense> findByCategoryId(Long categoryId);

    List<Expense> findByDateBetween(LocalDate startDate, LocalDate endDate);

    List<Expense> findByAmountBetween(BigDecimal minAmount, BigDecimal maxAmount);

    List<Expense> findByTitleContainingIgnoreCase(String keyword);

    @Query("SELECT e FROM Expense e WHERE e.budget.id = :budgetId AND e.date BETWEEN :startDate AND :endDate")
    List<Expense> findByBudgetAndDateRange(@Param("budgetId") Long budgetId,
                                           @Param("startDate") LocalDate startDate,
                                           @Param("endDate") LocalDate endDate);
}