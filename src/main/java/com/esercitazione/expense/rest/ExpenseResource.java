package com.esercitazione.expense.rest;

import com.esercitazione.expense.domain.entity.ExpenseRequest;
import com.esercitazione.expense.repository.ExpenseRequestRepository;
import com.esercitazione.expense.rest.dto.CreateExpenseDTO;
import com.esercitazione.expense.rest.dto.ExpenseResponseDTO;
import com.esercitazione.expense.service.ExpenseService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Path("/expense-requests")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ExpenseResource {

    @Inject
    ExpenseService expenseService;

    @Inject
    ExpenseRequestRepository repository;

    @POST
    public Response createRequest(@Valid CreateExpenseDTO dto) {
        ExpenseRequest request = expenseService.createRequest(dto);

        return Response.status(Response.Status.CREATED)
                .entity(ExpenseResponseDTO.fromEntity(request))
                .build();
    }

    @PUT
    @Path("/{id}/process-instance")
    public Response attachProcessInstance(@PathParam("id") Long id, Map<String, String> payload) {
        String processInstanceId = payload.get("processInstanceId");
        if (processInstanceId == null || processInstanceId.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "Il campo processInstanceId è obbligatorio."))
                    .build();
        }

        expenseService.updateProcessInstanceId(id, processInstanceId);
        return Response.ok(Map.of("message", "Process Instance ID aggiornato con successo.")).build();
    }

    @GET
    public List<ExpenseResponseDTO> getAll() {
        return repository.listAll().stream()
                .map(ExpenseResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        ExpenseRequest request = repository.findById(id);
        if (request == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Richiesta non trovata"))
                    .build();
        }
        return Response.ok(ExpenseResponseDTO.fromEntity(request)).build();
    }
}