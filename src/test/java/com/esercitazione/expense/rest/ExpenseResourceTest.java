package com.esercitazione.expense.rest;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
public class ExpenseResourceTest {

    @Test
    public void testCreateExpenseSuccess() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("employeeId", 1);
        payload.put("amount", 250.50);
        payload.put("description", "Rimborso benzina");

        given()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/expense-requests")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("status", is("PENDING_APPROVAL"));
    }

    @Test
    public void testCreateExpenseValidationError() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("employeeId", 1);
        payload.put("amount", -10.00);
        payload.put("description", "");

        given()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/expense-requests")
                .then()
                .statusCode(400);
    }
}