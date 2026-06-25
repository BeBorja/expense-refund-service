package com.esercitazione.expense.rest.dto;

import jakarta.validation.constraints.NotNull;

public class DecisionDTO {

    @NotNull(message = "L'approvazione (true/false) è obbligatoria")
    public Boolean approved;

    public String managerComment;
}