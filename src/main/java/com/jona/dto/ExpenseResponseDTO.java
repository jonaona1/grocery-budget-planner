package com.jona.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseResponseDTO {

    private Long id;
    private String title;
    private BigDecimal amount;
    private LocalDate date;
    private String categoryName;
    private String storeName;
    private String budgetName;
}