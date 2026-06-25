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

@UserTask(taskName = "SendRequestTask", processName = "expenseApproval")
public class ExpenseApproval__A43AF4AF_31DB_40E2_8C09_881197DD7170_TaskInput {

    public static ExpenseApproval__A43AF4AF_31DB_40E2_8C09_881197DD7170_TaskInput fromMap(Map<String, Object> params) {
        ExpenseApproval__A43AF4AF_31DB_40E2_8C09_881197DD7170_TaskInput item = new ExpenseApproval__A43AF4AF_31DB_40E2_8C09_881197DD7170_TaskInput();
        item.expenseRequestId = (Long) params.get("expenseRequestId");
        return item;
    }

    @UserTaskParam(value = ParamType.INPUT)
    private Long expenseRequestId;

    public Long getExpenseRequestId() {
        return expenseRequestId;
    }

    public void setExpenseRequestId(Long expenseRequestId) {
        this.expenseRequestId = expenseRequestId;
    }
}
//Task input for user task 'Send Request' in process 'expenseApproval'
