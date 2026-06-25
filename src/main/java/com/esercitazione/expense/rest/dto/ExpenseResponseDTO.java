package com.esercitazione.expense.rest.dto;

import com.esercitazione.expense.domain.ExpenseRequestStatus;
import com.esercitazione.expense.domain.entity.ExpenseRequest;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ExpenseResponseDTO {

    public Long id;
    public Long employeeId;
    public String employeeName;
    public BigDecimal amount;
    public String description;
    public ExpenseRequestStatus status;
    public String managerComment;
    public String processInstanceId;
    public LocalDateTime createdAt;

    public static ExpenseResponseDTO fromEntity(ExpenseRequest entity) {
        ExpenseResponseDTO dto = new ExpenseResponseDTO();
        dto.id = entity.id;

        if (entity.employee != null) {
            dto.employeeId = entity.employee.id;
            dto.employeeName = entity.employee.fullName;
        }

        dto.amount = entity.amount;
        dto.description = entity.description;
        dto.status = entity.status;
        dto.managerComment = entity.managerComment;
        dto.processInstanceId = entity.processInstanceId;
        dto.createdAt = entity.createdAt;
        return dto;
    }
}