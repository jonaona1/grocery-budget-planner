package com.jona;

import com.jona.entity.Budget;
import com.jona.entity.Expense;
import com.jona.repository.BudgetRepository;
import com.jona.repository.CategoryRepository;
import com.jona.repository.ExpenseRepository;
import com.jona.repository.StoreRepository;
import com.jona.service.impl.ExpenseServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @Mock
    private BudgetRepository budgetRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private StoreRepository storeRepository;

    @InjectMocks
    private ExpenseServiceImpl expenseService;

    @Test
    public void testDeleteExpense_ReturnsMoneyToBudget() {
        Budget budget = new Budget();
        budget.setSpentAmount(BigDecimal.valueOf(80));

        Expense expense = new Expense();
        expense.setAmount(BigDecimal.valueOf(30));
        expense.setBudget(budget);

        when(expenseRepository.findById(1L)).thenReturn(Optional.of(expense));

        expenseService.deleteExpense(1L);

        assertEquals(BigDecimal.valueOf(50), budget.getSpentAmount());
        verify(expenseRepository).delete(expense);
    }

    @Test
    public void testDeleteExpense_NotFound() {
        when(expenseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> expenseService.deleteExpense(99L));
    }
}
