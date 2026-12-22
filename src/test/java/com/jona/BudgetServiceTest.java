package com.jona;

import com.jona.dto.BudgetRequestDTO;
import com.jona.dto.BudgetResponseDTO;
import com.jona.entity.Budget;
import com.jona.repository.BudgetRepository;
import com.jona.repository.UserRepository;
import com.jona.service.impl.BudgetServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BudgetServiceTest {

    @Mock
    private BudgetRepository budgetRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private BudgetServiceImpl budgetService;

    @Test
    public void testCreateBudget() {
        BudgetRequestDTO request = new BudgetRequestDTO();
        request.setName("Test Budget");
        request.setTotalAmount(BigDecimal.valueOf(500));

        Budget savedBudget = new Budget();
        savedBudget.setId(1L);
        savedBudget.setName("Test Budget");
        savedBudget.setTotalAmount(BigDecimal.valueOf(500));
        savedBudget.setSpentAmount(BigDecimal.ZERO);

        when(budgetRepository.save(any(Budget.class))).thenReturn(savedBudget);

        BudgetResponseDTO response = budgetService.createBudget(request);

        assertNotNull(response);
        assertEquals("Test Budget", response.getName());
        assertEquals(BigDecimal.valueOf(500), response.getTotalAmount());
        verify(budgetRepository, times(1)).save(any(Budget.class));
    }

    @Test
    public void testGetBudgetById_NotFound() {
        when(budgetRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            budgetService.getBudgetById(99L);
        });

        assertEquals("Budget not found", exception.getMessage());
    }

    @Test
    public void testGetAllBudgets() {
        Budget budget = new Budget();
        budget.setId(1L);
        budget.setName("Test Budget");
        budget.setTotalAmount(BigDecimal.valueOf(500));
        budget.setSpentAmount(BigDecimal.ZERO);

        when(budgetRepository.findAll()).thenReturn(List.of(budget));

        List<BudgetResponseDTO> result = budgetService.getAllBudgets();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test Budget", result.get(0).getName());
    }
}