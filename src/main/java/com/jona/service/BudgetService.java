package com.jona.service;

import com.jona.dto.BudgetRequestDTO;
import com.jona.dto.BudgetResponseDTO;
import java.util.List;

public interface BudgetService {

    BudgetResponseDTO createBudget(BudgetRequestDTO request);

    List<BudgetResponseDTO> getAllBudgets();

    BudgetResponseDTO getBudgetById(Long id);

    BudgetResponseDTO getRemainingBudget(Long id);
}