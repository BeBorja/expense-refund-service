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

import org.kie.kogito.usertask.model.Attachment;
import org.kie.kogito.usertask.model.AttachmentInfo;
import org.kie.kogito.usertask.model.Comment;
import org.kie.kogito.process.workitem.TaskModel;

public class ExpenseApproval_TaskModelFactory {

    public static TaskModel from(org.kie.kogito.process.WorkItem workItem) {
        switch(workItem.getNodeId().toExternalFormat()) {
            case "UserTask_ManagerApproval":
                return ExpenseApproval_UserTask_ManagerApproval_TaskModel.from(workItem);
            case "_A43AF4AF-31DB-40E2-8C09-881197DD7170":
                return ExpenseApproval__A43AF4AF_31DB_40E2_8C09_881197DD7170_TaskModel.from(workItem);
            case "_E4FC4AFC-6231-47D0-962D-DCE4562DB124":
                return ExpenseApproval__E4FC4AFC_6231_47D0_962D_DCE4562DB124_TaskModel.from(workItem);
            case "_C1CB378C-0709-403F-B4B2-B053D97AA44A":
                return ExpenseApproval__C1CB378C_0709_403F_B4B2_B053D97AA44A_TaskModel.from(workItem);
            case "_020CE087-D3B9-48ED-8F6F-0A336553F714":
                return ExpenseApproval__020CE087_D3B9_48ED_8F6F_0A336553F714_TaskModel.from(workItem);
            default:
                throw new IllegalArgumentException("Invalid task name for work item " + workItem);
        }
    }
}
