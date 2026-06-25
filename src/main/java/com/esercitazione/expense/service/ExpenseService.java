package com.esercitazione.expense.service;

import com.esercitazione.expense.domain.ExpenseRequestStatus;
import com.esercitazione.expense.domain.entity.ExpenseRequest;
import com.esercitazione.expense.domain.entity.User;
import com.esercitazione.expense.repository.ExpenseRequestRepository;
import com.esercitazione.expense.rest.dto.CreateExpenseDTO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.math.BigDecimal;

@ApplicationScoped
public class ExpenseService {

    @Inject
    ExpenseRequestRepository repository;

    @Transactional
    public ExpenseRequest createRequest(CreateExpenseDTO dto) {
        User employee = User.findById(dto.employeeId);
        if (employee == null) {
            throw new WebApplicationException("Dipendente non trovato con ID: " + dto.employeeId, Response.Status.BAD_REQUEST);
        }

        ExpenseRequest request = new ExpenseRequest();
        request.employee = employee;
        request.amount = dto.amount;
        request.description = dto.description;
        request.status = ExpenseRequestStatus.PENDING_APPROVAL;

        repository.persist(request);
        return request;
    }

    @Transactional
    public void updateProcessInstanceId(Long id, String processInstanceId) {
        ExpenseRequest request = repository.findById(id);
        if (request != null) {
            request.processInstanceId = processInstanceId;
            repository.persistAndFlush(request);
        }
    }

    @Transactional
    public Long setPending(Long employeeId, Float amount, String description) {
        User employee = User.findById(employeeId);
        if (employee == null) {
            throw new IllegalArgumentException("Dipendente non trovato con ID: " + employeeId);
        }

        ExpenseRequest request = new ExpenseRequest();
        request.employee = employee;
        request.amount = amount != null ? BigDecimal.valueOf(amount) : BigDecimal.ZERO;
        request.description = description;
        request.status = ExpenseRequestStatus.PENDING_APPROVAL;

        repository.persist(request);

        System.out.println("[BPMN ACTION] Richiesta salvata a DB con ID: " + request.id + " in stato PENDING_APPROVAL");

        return request.id;
    }

    @Transactional
    public void setApproved(Long id, String comment) {
        ExpenseRequest entity = repository.findById(id);
        if (entity != null) {
            entity.status = ExpenseRequestStatus.APPROVED;
            entity.managerComment = comment;
            repository.persistAndFlush(entity);
            System.out.println("[BPMN ACTION] Richiesta " + id + " APPROVATA dal processo.");
        }
    }

    @Transactional
    public void setRejected(Long id, String comment) {
        ExpenseRequest entity = repository.findById(id);
        if (entity != null) {
            entity.status = ExpenseRequestStatus.REJECTED;
            entity.managerComment = comment;
            repository.persistAndFlush(entity);
            System.out.println("[BPMN ACTION] Richiesta " + id + " RIFIUTATA dal processo.");
        }
    }
}