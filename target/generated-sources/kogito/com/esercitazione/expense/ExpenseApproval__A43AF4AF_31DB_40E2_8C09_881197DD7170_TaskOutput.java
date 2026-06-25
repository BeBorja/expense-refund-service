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

import java.util.HashMap;
import java.util.Map;
import org.kie.kogito.MapOutput;
import org.kie.kogito.UserTask;
import org.kie.kogito.UserTaskParam.ParamType;
import org.kie.kogito.UserTaskParam;

@UserTask(taskName = "SendRequestTask", processName = "expenseApproval")
public class ExpenseApproval__A43AF4AF_31DB_40E2_8C09_881197DD7170_TaskOutput implements MapOutput {

    @Override
    public Map<String, Object> toMap() {
        Map<String, Object> params = new HashMap<>();
        params.put("amount", this.amount);
        params.put("managerComment", this.managerComment);
        params.put("description", this.description);
        params.put("expenseRequestId", this.expenseRequestId);
        return params;
    }

    public static ExpenseApproval__A43AF4AF_31DB_40E2_8C09_881197DD7170_TaskOutput fromMap(Map<String, Object> params) {
        com.esercitazione.expense.ExpenseApproval__A43AF4AF_31DB_40E2_8C09_881197DD7170_TaskOutput result = new ExpenseApproval__A43AF4AF_31DB_40E2_8C09_881197DD7170_TaskOutput();
        result.amount = (java.lang.Float) params.get("amount");
        result.managerComment = (java.lang.String) params.get("managerComment");
        result.description = (java.lang.String) params.get("description");
        result.expenseRequestId = (Long) params.get("expenseRequestId");
        return result;
    }

    @UserTaskParam(value = ParamType.OUTPUT)
    private java.lang.Float amount;

    public java.lang.Float getAmount() {
        return amount;
    }

    public void setAmount(java.lang.Float amount) {
        this.amount = amount;
    }

    @UserTaskParam(value = ParamType.OUTPUT)
    private java.lang.String managerComment;

    public java.lang.String getManagerComment() {
        return managerComment;
    }

    public void setManagerComment(java.lang.String managerComment) {
        this.managerComment = managerComment;
    }

    @UserTaskParam(value = ParamType.OUTPUT)
    private java.lang.String description;

    public java.lang.String getDescription() {
        return description;
    }

    public void setDescription(java.lang.String description) {
        this.description = description;
    }

    @UserTaskParam(value = ParamType.OUTPUT)
    private Long expenseRequestId;

    public Long getExpenseRequestId() {
        return expenseRequestId;
    }

    public void setExpenseRequestId(Long expenseRequestId) {
        this.expenseRequestId = expenseRequestId;
    }
}
//Task output for user task 'Send Request' in process 'expenseApproval'
