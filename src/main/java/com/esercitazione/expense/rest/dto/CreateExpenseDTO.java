package com.esercitazione.expense.rest.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public class CreateExpenseDTO {

    @NotNull(message = "L'ID del dipendente è obbligatorio")
    public Long employeeId;

    @NotNull(message = "L'importo è obbligatorio")
    @Positive(message = "L'importo deve essere maggiore di zero")
    public BigDecimal amount;

    @NotBlank(message = "La descrizione è obbligatoria")
    public String description;
}