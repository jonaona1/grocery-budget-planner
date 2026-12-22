package com.jona.service.impl;

import com.jona.dto.BudgetRequestDTO;
import com.jona.dto.BudgetResponseDTO;
import com.jona.entity.Budget;
import com.jona.entity.User;
import com.jona.repository.BudgetRepository;
import com.jona.repository.UserRepository;
import com.jona.service.BudgetService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BudgetServiceImpl implements BudgetService {

    private final BudgetRepository budgetRepository;
    private final UserRepository userRepository;

    public BudgetServiceImpl(BudgetRepository budgetRepository,
                             UserRepository userRepository) {
        this.budgetRepository = budgetRepository;
        this.userRepository = userRepository;
    }

    private BudgetResponseDTO toDTO(Budget budget) {
        BudgetResponseDTO dto = new BudgetResponseDTO();
        dto.setId(budget.getId());
        dto.setName(budget.getName());
        dto.setTotalAmount(budget.getTotalAmount());
        dto.setSpentAmount(budget.getSpentAmount());
        dto.setRemainingAmount(budget.getTotalAmount()
                .subtract(budget.getSpentAmount() != null
                        ? budget.getSpentAmount() : BigDecimal.ZERO));
        if (budget.getUser() != null) {
            dto.setUserName(budget.getUser().getName());
        }
        return dto;
    }

    @Override
    public BudgetResponseDTO createBudget(BudgetRequestDTO request) {
        Budget budget = new Budget();
        budget.setName(request.getName());
        budget.setTotalAmount(request.getTotalAmount());
        budget.setSpentAmount(BigDecimal.ZERO);

        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            budget.setUser(user);
        }

        return toDTO(budgetRepository.save(budget));
    }

    @Override
    public List<BudgetResponseDTO> getAllBudgets() {
        return budgetRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BudgetResponseDTO getBudgetById(Long id) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Budget not found"));
        return toDTO(budget);
    }

    @Override
    public BudgetResponseDTO getRemainingBudget(Long id) {
        return getBudgetById(id);
    }
}