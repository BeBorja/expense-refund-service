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

@UserTask(taskName = "ManagerApprovalTask", processName = "expenseApproval")
public class ExpenseApproval_UserTask_ManagerApproval_TaskOutput implements MapOutput {

    @Override
    public Map<String, Object> toMap() {
        Map<String, Object> params = new HashMap<>();
        params.put("approved", this.approved);
        params.put("managerComment", this.managerComment);
        return params;
    }

    public static ExpenseApproval_UserTask_ManagerApproval_TaskOutput fromMap(Map<String, Object> params) {
        com.esercitazione.expense.ExpenseApproval_UserTask_ManagerApproval_TaskOutput result = new ExpenseApproval_UserTask_ManagerApproval_TaskOutput();
        result.approved = (java.lang.Boolean) params.get("approved");
        result.managerComment = (java.lang.String) params.get("managerComment");
        return result;
    }

    @UserTaskParam(value = ParamType.OUTPUT)
    private java.lang.Boolean approved;

    public java.lang.Boolean getApproved() {
        return approved;
    }

    public void setApproved(java.lang.Boolean approved) {
        this.approved = approved;
    }

    @UserTaskParam(value = ParamType.OUTPUT)
    private java.lang.String managerComment;

    public java.lang.String getManagerComment() {
        return managerComment;
    }

    public void setManagerComment(java.lang.String managerComment) {
        this.managerComment = managerComment;
    }
}
//Task output for user task 'Manager Approval' in process 'expenseApproval'
