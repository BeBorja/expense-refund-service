package com.esercitazione.expense.repository;

import com.esercitazione.expense.domain.entity.ExpenseRequest;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ExpenseRequestRepository implements PanacheRepository<ExpenseRequest> {

}
