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

@UserTask(taskName = "Approve", processName = "expenseApproval")
public class ExpenseApproval__E4FC4AFC_6231_47D0_962D_DCE4562DB124_TaskOutput implements MapOutput {

    @Override
    public Map<String, Object> toMap() {
        Map<String, Object> params = new HashMap<>();
        return params;
    }

    public static ExpenseApproval__E4FC4AFC_6231_47D0_962D_DCE4562DB124_TaskOutput fromMap(Map<String, Object> params) {
        com.esercitazione.expense.ExpenseApproval__E4FC4AFC_6231_47D0_962D_DCE4562DB124_TaskOutput result = new ExpenseApproval__E4FC4AFC_6231_47D0_962D_DCE4562DB124_TaskOutput();
        return result;
    }
}
//Task output for user task 'Approve' in process 'expenseApproval'
