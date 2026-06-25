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

import java.util.Map;
import org.kie.kogito.UserTask;
import org.kie.kogito.UserTaskParam.ParamType;
import org.kie.kogito.UserTaskParam;

@UserTask(taskName = "ManagerApprovalTask", processName = "expenseApproval")
public class ExpenseApproval_UserTask_ManagerApproval_TaskInput {

    public static ExpenseApproval_UserTask_ManagerApproval_TaskInput fromMap(Map<String, Object> params) {
        ExpenseApproval_UserTask_ManagerApproval_TaskInput item = new ExpenseApproval_UserTask_ManagerApproval_TaskInput();
        item.amount = (java.lang.Float) params.get("amount");
        item.employeeId = (Long) params.get("employeeId");
        item.requestDescription = (java.lang.String) params.get("requestDescription");
        return item;
    }

    @UserTaskParam(value = ParamType.INPUT)
    private java.lang.Float amount;

    public java.lang.Float getAmount() {
        return amount;
    }

    public void setAmount(java.lang.Float amount) {
        this.amount = amount;
    }

    @UserTaskParam(value = ParamType.INPUT)
    private Long employeeId;

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    @UserTaskParam(value = ParamType.INPUT)
    private java.lang.String requestDescription;

    public java.lang.String getRequestDescription() {
        return requestDescription;
    }

    public void setRequestDescription(java.lang.String requestDescription) {
        this.requestDescription = requestDescription;
    }
}
//Task input for user task 'Manager Approval' in process 'expenseApproval'
