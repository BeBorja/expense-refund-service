/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package com.esercitazione.expense;

import org.kie.kogito.MapInput;
import org.kie.kogito.MapInputId;
import org.kie.kogito.MapOutput;
import java.util.Map;
import java.util.HashMap;
import org.kie.kogito.MappableToModel;
import org.kie.kogito.Model;

@org.kie.kogito.codegen.Generated(value = "kogito-codegen", reference = "expenseApproval", name = "ExpenseApproval", hidden = false)
public class ExpenseApprovalModel implements org.kie.kogito.Model, MapInput, MapInputId, MapOutput, MappableToModel<ExpenseApprovalModelOutput> {

    private String id;

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return this.id;
    }

    @org.kie.kogito.codegen.VariableInfo(tags = "")
    @com.fasterxml.jackson.annotation.JsonProperty(value = "approved")
    @jakarta.validation.Valid()
    private java.lang.Boolean approved;

    public java.lang.Boolean getApproved() {
        return approved;
    }

    public void setApproved(java.lang.Boolean approved) {
        this.approved = approved;
    }

    @org.kie.kogito.codegen.VariableInfo(tags = "")
    @com.fasterxml.jackson.annotation.JsonProperty(value = "amount")
    @jakarta.validation.Valid()
    private java.lang.Float amount;

    public java.lang.Float getAmount() {
        return amount;
    }

    public void setAmount(java.lang.Float amount) {
        this.amount = amount;
    }

    @org.kie.kogito.codegen.VariableInfo(tags = "")
    @com.fasterxml.jackson.annotation.JsonProperty(value = "managerComment")
    @jakarta.validation.Valid()
    private java.lang.String managerComment;

    public java.lang.String getManagerComment() {
        return managerComment;
    }

    public void setManagerComment(java.lang.String managerComment) {
        this.managerComment = managerComment;
    }

    @org.kie.kogito.codegen.VariableInfo(tags = "")
    @com.fasterxml.jackson.annotation.JsonProperty(value = "description")
    @jakarta.validation.Valid()
    private java.lang.String description;

    public java.lang.String getDescription() {
        return description;
    }

    public void setDescription(java.lang.String description) {
        this.description = description;
    }

    @org.kie.kogito.codegen.VariableInfo(tags = "")
    @com.fasterxml.jackson.annotation.JsonProperty(value = "employeeId")
    @jakarta.validation.Valid()
    private Long employeeId;

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    @org.kie.kogito.codegen.VariableInfo(tags = "")
    @com.fasterxml.jackson.annotation.JsonProperty(value = "expenseRequestId")
    @jakarta.validation.Valid()
    private Long expenseRequestId;

    public Long getExpenseRequestId() {
        return expenseRequestId;
    }

    public void setExpenseRequestId(Long expenseRequestId) {
        this.expenseRequestId = expenseRequestId;
    }

    @Override()
    public ExpenseApprovalModelOutput toModel() {
        ExpenseApprovalModelOutput result = new ExpenseApprovalModelOutput();
        result.setId(getId());
        result.setApproved(getApproved());
        result.setAmount(getAmount());
        result.setManagerComment(getManagerComment());
        result.setDescription(getDescription());
        result.setEmployeeId(getEmployeeId());
        result.setExpenseRequestId(getExpenseRequestId());
        return result;
    }
}
