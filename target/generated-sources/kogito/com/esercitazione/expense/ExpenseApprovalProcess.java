package com.esercitazione.expense;

import com.esercitazione.expense.ExpenseApprovalModel;
import org.kie.api.definition.process.Process;
import org.jbpm.ruleflow.core.RuleFlowProcessFactory;
import org.jbpm.process.core.datatype.impl.type.ObjectDataType;
import org.drools.core.util.KieFunctions;
import org.jbpm.process.core.datatype.impl.type.BooleanDataType;
import org.jbpm.process.core.datatype.impl.type.StringDataType;
import org.jbpm.process.core.datatype.impl.type.FloatDataType;

@jakarta.enterprise.context.ApplicationScoped()
@jakarta.inject.Named("expenseApproval")
@io.quarkus.runtime.Startup()
public class ExpenseApprovalProcess extends org.kie.kogito.process.impl.AbstractProcess<com.esercitazione.expense.ExpenseApprovalModel> {

    public ExpenseApprovalProcess(org.kie.kogito.app.Application app, org.kie.kogito.correlation.CorrelationService correlations) {
        this(app, correlations, new org.kie.kogito.handlers.ExpenseService_setPending__020CE087_D3B9_48ED_8F6F_0A336553F714_Handler(), new org.kie.kogito.handlers.ExpenseService_setRejected__C1CB378C_0709_403F_B4B2_B053D97AA44A_Handler(), new org.kie.kogito.handlers.ExpenseService_setApproved__E4FC4AFC_6231_47D0_962D_DCE4562DB124_Handler());
    }

    @jakarta.inject.Inject()
    public ExpenseApprovalProcess(org.kie.kogito.app.Application app, org.kie.kogito.correlation.CorrelationService correlations, org.kie.kogito.handlers.ExpenseService_setPending__020CE087_D3B9_48ED_8F6F_0A336553F714_Handler expenseService_setPending__020CE087_D3B9_48ED_8F6F_0A336553F714_Handler, org.kie.kogito.handlers.ExpenseService_setRejected__C1CB378C_0709_403F_B4B2_B053D97AA44A_Handler expenseService_setRejected__C1CB378C_0709_403F_B4B2_B053D97AA44A_Handler, org.kie.kogito.handlers.ExpenseService_setApproved__E4FC4AFC_6231_47D0_962D_DCE4562DB124_Handler expenseService_setApproved__E4FC4AFC_6231_47D0_962D_DCE4562DB124_Handler) {
        super(app, java.util.Arrays.asList(expenseService_setPending__020CE087_D3B9_48ED_8F6F_0A336553F714_Handler, expenseService_setRejected__C1CB378C_0709_403F_B4B2_B053D97AA44A_Handler, expenseService_setApproved__E4FC4AFC_6231_47D0_962D_DCE4562DB124_Handler), correlations);
        activate();
    }

    public ExpenseApprovalProcess() {
    }

    @Override()
    public com.esercitazione.expense.ExpenseApprovalProcessInstance createInstance(com.esercitazione.expense.ExpenseApprovalModel value) {
        return new com.esercitazione.expense.ExpenseApprovalProcessInstance(this, value, this.createProcessRuntime());
    }

    public com.esercitazione.expense.ExpenseApprovalProcessInstance createInstance(java.lang.String businessKey, com.esercitazione.expense.ExpenseApprovalModel value) {
        return new com.esercitazione.expense.ExpenseApprovalProcessInstance(this, value, businessKey, this.createProcessRuntime());
    }

    public com.esercitazione.expense.ExpenseApprovalProcessInstance createInstance(java.lang.String businessKey, org.kie.kogito.correlation.CompositeCorrelation correlation, com.esercitazione.expense.ExpenseApprovalModel value) {
        return new com.esercitazione.expense.ExpenseApprovalProcessInstance(this, value, businessKey, this.createProcessRuntime(), correlation);
    }

    @Override()
    public com.esercitazione.expense.ExpenseApprovalModel createModel() {
        return new com.esercitazione.expense.ExpenseApprovalModel();
    }

    public com.esercitazione.expense.ExpenseApprovalProcessInstance createInstance(org.kie.kogito.Model value) {
        return this.createInstance((com.esercitazione.expense.ExpenseApprovalModel) value);
    }

    public com.esercitazione.expense.ExpenseApprovalProcessInstance createInstance(java.lang.String businessKey, org.kie.kogito.Model value) {
        return this.createInstance(businessKey, (com.esercitazione.expense.ExpenseApprovalModel) value);
    }

    public com.esercitazione.expense.ExpenseApprovalProcessInstance createInstance(org.kie.api.runtime.process.WorkflowProcessInstance wpi) {
        return new com.esercitazione.expense.ExpenseApprovalProcessInstance(this, this.createModel(), this.createProcessRuntime(), wpi);
    }

    public com.esercitazione.expense.ExpenseApprovalProcessInstance createReadOnlyInstance(org.kie.api.runtime.process.WorkflowProcessInstance wpi) {
        return new com.esercitazione.expense.ExpenseApprovalProcessInstance(this, this.createModel(), wpi);
    }

    protected org.kie.api.definition.process.Process process() {
        RuleFlowProcessFactory factory = RuleFlowProcessFactory.createProcess("expenseApproval", true);
        factory.variable("expenseRequestId", org.jbpm.process.core.datatype.DataTypeResolver.fromClass(Long.class), java.util.Map.of("expenseRequestId", "expenseRequestId", "ItemSubjectRef", "_expenseRequestIdItem"));
        factory.variable("approved", org.jbpm.process.core.datatype.DataTypeResolver.fromClass(java.lang.Boolean.class), java.util.Map.of("approved", "approved", "ItemSubjectRef", "_approvedItem"));
        factory.variable("managerComment", org.jbpm.process.core.datatype.DataTypeResolver.fromClass(java.lang.String.class), java.util.Map.of("managerComment", "managerComment", "ItemSubjectRef", "_managerCommentItem"));
        factory.variable("employeeId", org.jbpm.process.core.datatype.DataTypeResolver.fromClass(Long.class), java.util.Map.of("employeeId", "employeeId", "ItemSubjectRef", "_employeeIdItem"));
        factory.variable("description", org.jbpm.process.core.datatype.DataTypeResolver.fromClass(java.lang.String.class), java.util.Map.of("description", "description", "ItemSubjectRef", "_descriptionItem"));
        factory.variable("amount", org.jbpm.process.core.datatype.DataTypeResolver.fromClass(java.lang.Float.class), java.util.Map.of("amount", "amount", "ItemSubjectRef", "_amountItem"));
        factory.name("Expense Approval Process");
        factory.packageName("com.esercitazione.expense");
        factory.dynamic(false);
        factory.version("1.0");
        factory.type("BPMN");
        factory.visibility("Public");
        factory.metaData("jbpm.enable.multi.con", null);
        factory.metaData("jbpm.transactions.enable", "true");
        factory.metaData("TargetNamespace", "http://www.omg.org/bpmn20");
        org.jbpm.ruleflow.core.factory.WorkItemNodeFactory<?> workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714 = factory.workItemNode(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_020CE087-D3B9-48ED-8F6F-0A336553F714"));
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.name("setPending");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.workName("com.esercitazione.expense.service.ExpenseService_setPending__020CE087_D3B9_48ED_8F6F_0A336553F714_Handler");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.workParameter("Interface", "com.esercitazione.expense.service.ExpenseService");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.workParameter("NodeName", "setPending");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.workParameter("Operation", "setPending");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.workParameter("UNIQUE_TASK_ID", "_020CE087-D3B9-48ED-8F6F-0A336553F714");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.workParameter("implementation", "Java");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.workParameter("interfaceImplementationRef", "com.esercitazione.expense.service.ExpenseService");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.workParameter("operationImplementationRef", "setPending");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("employeeId", "employeeId", "Long", null)), new org.jbpm.workflow.core.impl.DataDefinition("_020CE087-D3B9-48ED-8F6F-0A336553F714_employeeIdInputX", "employeeId", "Long", null), null, null));
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("amount", "amount", "java.lang.Float", null)), new org.jbpm.workflow.core.impl.DataDefinition("_020CE087-D3B9-48ED-8F6F-0A336553F714_amountInputX", "amount", "Float", null), null, null));
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("description", "description", "java.lang.String", null)), new org.jbpm.workflow.core.impl.DataDefinition("_020CE087-D3B9-48ED-8F6F-0A336553F714_descriptionInputX", "description", "String", null), null, null));
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.mapDataOutputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("_020CE087-D3B9-48ED-8F6F-0A336553F714_expenseRequestIdOutputX", "expenseRequestId", "Long", null)), new org.jbpm.workflow.core.impl.DataDefinition("expenseRequestId", "expenseRequestId", "Long", null), null, null));
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.done();
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.metaData("UniqueId", "_020CE087-D3B9-48ED-8F6F-0A336553F714");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.metaData("Implementation", "Java");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.metaData("elementname", "setPending");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.metaData("Type", "Service Task");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.metaData("OperationRef", "_020CE087-D3B9-48ED-8F6F-0A336553F714_ServiceOperation");
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.metaData("x", 694);
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.metaData("width", 154);
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.metaData("y", 101);
        workItemNode_020CE087_D3B9_48ED_8F6F_0A336553F714.metaData("height", 102);
        org.jbpm.ruleflow.core.factory.WorkItemNodeFactory<?> workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A = factory.workItemNode(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_C1CB378C-0709-403F-B4B2-B053D97AA44A"));
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.name("Reject");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.workName("com.esercitazione.expense.service.ExpenseService_setRejected__C1CB378C_0709_403F_B4B2_B053D97AA44A_Handler");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.workParameter("Interface", "com.esercitazione.expense.service.ExpenseService");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.workParameter("NodeName", "Reject");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.workParameter("Operation", "setRejected");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.workParameter("UNIQUE_TASK_ID", "_C1CB378C-0709-403F-B4B2-B053D97AA44A");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.workParameter("implementation", "Java");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.workParameter("interfaceImplementationRef", "com.esercitazione.expense.service.ExpenseService");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.workParameter("operationImplementationRef", "setRejected");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("expenseRequestId", "expenseRequestId", "Long", null)), new org.jbpm.workflow.core.impl.DataDefinition("_C1CB378C-0709-403F-B4B2-B053D97AA44A_idInputX", "id", "Long", null), null, null));
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("managerComment", "managerComment", "java.lang.String", null)), new org.jbpm.workflow.core.impl.DataDefinition("_C1CB378C-0709-403F-B4B2-B053D97AA44A_commentInputX", "comment", "String", null), null, null));
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.done();
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.metaData("UniqueId", "_C1CB378C-0709-403F-B4B2-B053D97AA44A");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.metaData("Implementation", "Java");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.metaData("elementname", "Reject");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.metaData("Type", "Service Task");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.metaData("OperationRef", "_C1CB378C-0709-403F-B4B2-B053D97AA44A_ServiceOperation");
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.metaData("x", 1133);
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.metaData("width", 154);
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.metaData("y", 412);
        workItemNode_C1CB378C_0709_403F_B4B2_B053D97AA44A.metaData("height", 102);
        org.jbpm.ruleflow.core.factory.WorkItemNodeFactory<?> workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124 = factory.workItemNode(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_E4FC4AFC-6231-47D0-962D-DCE4562DB124"));
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.name("Approve");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.workName("com.esercitazione.expense.service.ExpenseService_setApproved__E4FC4AFC_6231_47D0_962D_DCE4562DB124_Handler");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.workParameter("Interface", "com.esercitazione.expense.service.ExpenseService");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.workParameter("NodeName", "Approve");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.workParameter("Operation", "setApproved");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.workParameter("UNIQUE_TASK_ID", "_E4FC4AFC-6231-47D0-962D-DCE4562DB124");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.workParameter("implementation", "Java");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.workParameter("interfaceImplementationRef", "com.esercitazione.expense.service.ExpenseService");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.workParameter("operationImplementationRef", "setApproved");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("expenseRequestId", "expenseRequestId", "Long", null)), new org.jbpm.workflow.core.impl.DataDefinition("_E4FC4AFC-6231-47D0-962D-DCE4562DB124_idInputX", "id", "Long", null), null, null));
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("managerComment", "managerComment", "java.lang.String", null)), new org.jbpm.workflow.core.impl.DataDefinition("_E4FC4AFC-6231-47D0-962D-DCE4562DB124_commentInputX", "comment", "String", null), null, null));
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.done();
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.metaData("UniqueId", "_E4FC4AFC-6231-47D0-962D-DCE4562DB124");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.metaData("Implementation", "Java");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.metaData("elementname", "Approve");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.metaData("Type", "Service Task");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.metaData("OperationRef", "_E4FC4AFC-6231-47D0-962D-DCE4562DB124_ServiceOperation");
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.metaData("x", 1133);
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.metaData("width", 154);
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.metaData("y", 190);
        workItemNode_E4FC4AFC_6231_47D0_962D_DCE4562DB124.metaData("height", 102);
        org.jbpm.ruleflow.core.factory.HumanTaskNodeFactory<?> humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170 = factory.humanTaskNode(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_A43AF4AF-31DB-40E2-8C09-881197DD7170"));
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.name("Send Request");
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.workParameter("GroupId", "employee");
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.workParameter("NodeName", "Send Request");
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.workParameter("Skippable", "false");
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.workParameter("TaskName", "SendRequestTask");
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.workParameter("UNIQUE_TASK_ID", "_A43AF4AF-31DB-40E2-8C09-881197DD7170");
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(), new org.jbpm.workflow.core.impl.DataDefinition("_A43AF4AF-31DB-40E2-8C09-881197DD7170_TaskNameInputX", "TaskName", "Object", null), java.util.Arrays.asList(new org.jbpm.workflow.core.node.Assignment(null, new org.jbpm.workflow.core.impl.DataDefinition("a3a723b1-5da7-4ff5-9401-b9b37367f95b", "EXPRESSION (SendRequestTask)", "java.lang.Object", "SendRequestTask"), new org.jbpm.workflow.core.impl.DataDefinition("_A43AF4AF-31DB-40E2-8C09-881197DD7170_TaskNameInputX", "TaskName", "Object", null))), null));
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("expenseRequestId", "expenseRequestId", "Long", null)), new org.jbpm.workflow.core.impl.DataDefinition("_A43AF4AF-31DB-40E2-8C09-881197DD7170_expenseRequestIdInputX", "expenseRequestId", "Long", null), null, null));
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(), new org.jbpm.workflow.core.impl.DataDefinition("_A43AF4AF-31DB-40E2-8C09-881197DD7170_SkippableInputX", "Skippable", "Object", null), java.util.Arrays.asList(new org.jbpm.workflow.core.node.Assignment(null, new org.jbpm.workflow.core.impl.DataDefinition("e893c3c5-b071-437a-8828-3e26885d7949", "EXPRESSION (false)", "java.lang.Object", "false"), new org.jbpm.workflow.core.impl.DataDefinition("_A43AF4AF-31DB-40E2-8C09-881197DD7170_SkippableInputX", "Skippable", "Object", null))), null));
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(), new org.jbpm.workflow.core.impl.DataDefinition("_A43AF4AF-31DB-40E2-8C09-881197DD7170_GroupIdInputX", "GroupId", "Object", null), java.util.Arrays.asList(new org.jbpm.workflow.core.node.Assignment(null, new org.jbpm.workflow.core.impl.DataDefinition("b427adc5-c038-4c1c-830a-b89e9ea3f496", "EXPRESSION (employee)", "java.lang.Object", "employee"), new org.jbpm.workflow.core.impl.DataDefinition("_A43AF4AF-31DB-40E2-8C09-881197DD7170_GroupIdInputX", "GroupId", "Object", null))), null));
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.mapDataOutputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("_A43AF4AF-31DB-40E2-8C09-881197DD7170_managerCommentOutputX", "managerComment", "String", null)), new org.jbpm.workflow.core.impl.DataDefinition("managerComment", "managerComment", "java.lang.String", null), null, null));
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.mapDataOutputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("_A43AF4AF-31DB-40E2-8C09-881197DD7170_expenseRequestIdOutputX", "expenseRequestId", "Long", null)), new org.jbpm.workflow.core.impl.DataDefinition("expenseRequestId", "expenseRequestId", "Long", null), null, null));
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.mapDataOutputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("_A43AF4AF-31DB-40E2-8C09-881197DD7170_amountOutputX", "amount", "Float", null)), new org.jbpm.workflow.core.impl.DataDefinition("amount", "amount", "java.lang.Float", null), null, null));
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.mapDataOutputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("_A43AF4AF-31DB-40E2-8C09-881197DD7170_descriptionOutputX", "description", "String", null)), new org.jbpm.workflow.core.impl.DataDefinition("description", "description", "java.lang.String", null), null, null));
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.done();
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.metaData("UniqueId", "_A43AF4AF-31DB-40E2-8C09-881197DD7170");
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.metaData("elementname", "Send Request");
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.metaData("x", 396);
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.metaData("width", 160);
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.metaData("y", 112);
        humanTaskNode_A43AF4AF_31DB_40E2_8C09_881197DD7170.metaData("height", 80);
        org.jbpm.ruleflow.core.factory.StartNodeFactory<?> startNodeStartEvent_ExpenseCreated = factory.startNode(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("StartEvent_ExpenseCreated"));
        startNodeStartEvent_ExpenseCreated.name("start");
        startNodeStartEvent_ExpenseCreated.interrupting(true);
        startNodeStartEvent_ExpenseCreated.metaData("UniqueId", "StartEvent_ExpenseCreated");
        startNodeStartEvent_ExpenseCreated.metaData("elementname", "start");
        startNodeStartEvent_ExpenseCreated.metaData("EventType", "none");
        startNodeStartEvent_ExpenseCreated.metaData("x", 123);
        startNodeStartEvent_ExpenseCreated.metaData("width", 56);
        startNodeStartEvent_ExpenseCreated.metaData("y", 124);
        startNodeStartEvent_ExpenseCreated.metaData("height", 56);
        startNodeStartEvent_ExpenseCreated.done();
        org.jbpm.ruleflow.core.factory.HumanTaskNodeFactory<?> humanTaskNodeUserTask_ManagerApproval = factory.humanTaskNode(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("UserTask_ManagerApproval"));
        humanTaskNodeUserTask_ManagerApproval.name("Manager Approval");
        humanTaskNodeUserTask_ManagerApproval.workParameter("GroupId", "manager");
        humanTaskNodeUserTask_ManagerApproval.workParameter("NodeName", "Manager Approval");
        humanTaskNodeUserTask_ManagerApproval.workParameter("Skippable", "false");
        humanTaskNodeUserTask_ManagerApproval.workParameter("TaskName", "ManagerApprovalTask");
        humanTaskNodeUserTask_ManagerApproval.workParameter("UNIQUE_TASK_ID", "UserTask_ManagerApproval");
        humanTaskNodeUserTask_ManagerApproval.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(), new org.jbpm.workflow.core.impl.DataDefinition("UserTask_ManagerApproval_TaskNameInputX", "TaskName", "Object", null), java.util.Arrays.asList(new org.jbpm.workflow.core.node.Assignment(null, new org.jbpm.workflow.core.impl.DataDefinition("d2dccd8c-3ca6-49f3-bee9-2742708859c4", "EXPRESSION (ManagerApprovalTask)", "java.lang.Object", "ManagerApprovalTask"), new org.jbpm.workflow.core.impl.DataDefinition("UserTask_ManagerApproval_TaskNameInputX", "TaskName", "Object", null))), null));
        humanTaskNodeUserTask_ManagerApproval.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("employeeId", "employeeId", "Long", null)), new org.jbpm.workflow.core.impl.DataDefinition("UserTask_ManagerApproval_employeeIdInputX", "employeeId", "Long", null), null, null));
        humanTaskNodeUserTask_ManagerApproval.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("amount", "amount", "java.lang.Float", null)), new org.jbpm.workflow.core.impl.DataDefinition("UserTask_ManagerApproval_amountInputX", "amount", "Float", null), null, null));
        humanTaskNodeUserTask_ManagerApproval.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("description", "description", "java.lang.String", null)), new org.jbpm.workflow.core.impl.DataDefinition("UserTask_ManagerApproval_requestDescriptionInputX", "requestDescription", "String", null), null, null));
        humanTaskNodeUserTask_ManagerApproval.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(), new org.jbpm.workflow.core.impl.DataDefinition("UserTask_ManagerApproval_SkippableInputX", "Skippable", "Object", null), java.util.Arrays.asList(new org.jbpm.workflow.core.node.Assignment(null, new org.jbpm.workflow.core.impl.DataDefinition("7dae619e-3ede-4984-a552-d4166ef0e034", "EXPRESSION (false)", "java.lang.Object", "false"), new org.jbpm.workflow.core.impl.DataDefinition("UserTask_ManagerApproval_SkippableInputX", "Skippable", "Object", null))), null));
        humanTaskNodeUserTask_ManagerApproval.mapDataInputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(), new org.jbpm.workflow.core.impl.DataDefinition("UserTask_ManagerApproval_GroupIdInputX", "GroupId", "Object", null), java.util.Arrays.asList(new org.jbpm.workflow.core.node.Assignment(null, new org.jbpm.workflow.core.impl.DataDefinition("5f30d86e-bb43-4228-a422-520a3aa78f03", "EXPRESSION (manager)", "java.lang.Object", "manager"), new org.jbpm.workflow.core.impl.DataDefinition("UserTask_ManagerApproval_GroupIdInputX", "GroupId", "Object", null))), null));
        humanTaskNodeUserTask_ManagerApproval.mapDataOutputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("UserTask_ManagerApproval_approvedOutputX", "approved", "Boolean", null)), new org.jbpm.workflow.core.impl.DataDefinition("approved", "approved", "java.lang.Boolean", null), null, null));
        humanTaskNodeUserTask_ManagerApproval.mapDataOutputAssociation(new org.jbpm.workflow.core.impl.DataAssociation(java.util.Arrays.asList(new org.jbpm.workflow.core.impl.DataDefinition("UserTask_ManagerApproval_managerCommentOutputX", "managerComment", "String", null)), new org.jbpm.workflow.core.impl.DataDefinition("managerComment", "managerComment", "java.lang.String", null), null, null));
        humanTaskNodeUserTask_ManagerApproval.done();
        humanTaskNodeUserTask_ManagerApproval.metaData("UniqueId", "UserTask_ManagerApproval");
        humanTaskNodeUserTask_ManagerApproval.metaData("elementname", "Manager Approval");
        humanTaskNodeUserTask_ManagerApproval.metaData("x", 691);
        humanTaskNodeUserTask_ManagerApproval.metaData("width", 160);
        humanTaskNodeUserTask_ManagerApproval.metaData("y", 312);
        humanTaskNodeUserTask_ManagerApproval.metaData("height", 80);
        org.jbpm.ruleflow.core.factory.SplitFactory<?> splitNodeGateway_ApprovalDecision = factory.splitNode(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("Gateway_ApprovalDecision"));
        splitNodeGateway_ApprovalDecision.name("Approved?");
        splitNodeGateway_ApprovalDecision.type(2);
        splitNodeGateway_ApprovalDecision.metaData("UniqueId", "Gateway_ApprovalDecision");
        splitNodeGateway_ApprovalDecision.metaData("elementname", "Approved?");
        splitNodeGateway_ApprovalDecision.metaData("x", 931);
        splitNodeGateway_ApprovalDecision.metaData("width", 56);
        splitNodeGateway_ApprovalDecision.metaData("y", 324);
        splitNodeGateway_ApprovalDecision.metaData("Default", null);
        splitNodeGateway_ApprovalDecision.metaData("height", 56);
        splitNodeGateway_ApprovalDecision.constraint(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_C1CB378C-0709-403F-B4B2-B053D97AA44A"), "Flow_Decision_To_Rejected", "DROOLS_DEFAULT", "java", kcontext -> {
            java.lang.Boolean approved = (java.lang.Boolean) kcontext.getVariable("approved");
            return approved != null && !approved;
        }, 0, false);
        splitNodeGateway_ApprovalDecision.constraint(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_E4FC4AFC-6231-47D0-962D-DCE4562DB124"), "Flow_Decision_To_Approved", "DROOLS_DEFAULT", "java", kcontext -> {
            java.lang.Boolean approved = (java.lang.Boolean) kcontext.getVariable("approved");
            return approved != null && approved;
        }, 0, false);
        splitNodeGateway_ApprovalDecision.done();
        splitNodeGateway_ApprovalDecision.constraint(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_C1CB378C-0709-403F-B4B2-B053D97AA44A"), "Flow_Decision_To_Rejected", "DROOLS_DEFAULT", "java", kcontext -> {
            java.lang.Boolean approved = (java.lang.Boolean) kcontext.getVariable("approved");
            return approved != null && !approved;
        }, 0, false);
        splitNodeGateway_ApprovalDecision.constraint(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_E4FC4AFC-6231-47D0-962D-DCE4562DB124"), "Flow_Decision_To_Approved", "DROOLS_DEFAULT", "java", kcontext -> {
            java.lang.Boolean approved = (java.lang.Boolean) kcontext.getVariable("approved");
            return approved != null && approved;
        }, 0, false);
        org.jbpm.ruleflow.core.factory.EndNodeFactory<?> endNodeEndEvent_Approved = factory.endNode(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("EndEvent_Approved"));
        endNodeEndEvent_Approved.name("end");
        endNodeEndEvent_Approved.terminate(false);
        endNodeEndEvent_Approved.metaData("UniqueId", "EndEvent_Approved");
        endNodeEndEvent_Approved.metaData("elementname", "end");
        endNodeEndEvent_Approved.metaData("x", 1418);
        endNodeEndEvent_Approved.metaData("width", 56);
        endNodeEndEvent_Approved.metaData("y", 213);
        endNodeEndEvent_Approved.metaData("height", 56);
        endNodeEndEvent_Approved.done();
        org.jbpm.ruleflow.core.factory.EndNodeFactory<?> endNodeEndEvent_Rejected = factory.endNode(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("EndEvent_Rejected"));
        endNodeEndEvent_Rejected.name("end");
        endNodeEndEvent_Rejected.terminate(false);
        endNodeEndEvent_Rejected.metaData("UniqueId", "EndEvent_Rejected");
        endNodeEndEvent_Rejected.metaData("elementname", "end");
        endNodeEndEvent_Rejected.metaData("x", 1418);
        endNodeEndEvent_Rejected.metaData("width", 56);
        endNodeEndEvent_Rejected.metaData("y", 435);
        endNodeEndEvent_Rejected.metaData("height", 56);
        endNodeEndEvent_Rejected.done();
        factory.connection(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_A43AF4AF-31DB-40E2-8C09-881197DD7170"), org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_020CE087-D3B9-48ED-8F6F-0A336553F714"), "_26D7A8D1-2213-4C98-9190-D8A5A6E1A05B");
        factory.connection(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("Gateway_ApprovalDecision"), org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_C1CB378C-0709-403F-B4B2-B053D97AA44A"), "Flow_Decision_To_Rejected");
        factory.connection(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("Gateway_ApprovalDecision"), org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_E4FC4AFC-6231-47D0-962D-DCE4562DB124"), "Flow_Decision_To_Approved");
        factory.connection(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("StartEvent_ExpenseCreated"), org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_A43AF4AF-31DB-40E2-8C09-881197DD7170"), "Flow_Start_To_ManagerApproval");
        factory.connection(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_020CE087-D3B9-48ED-8F6F-0A336553F714"), org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("UserTask_ManagerApproval"), "_5B55EE30-4F90-4594-A760-BD757C43393A");
        factory.connection(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("UserTask_ManagerApproval"), org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("Gateway_ApprovalDecision"), "Flow_ManagerApproval_To_Decision");
        factory.connection(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_E4FC4AFC-6231-47D0-962D-DCE4562DB124"), org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("EndEvent_Approved"), "_139572BC-26F6-4C23-951B-CEDF93CB56C5");
        factory.connection(org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("_C1CB378C-0709-403F-B4B2-B053D97AA44A"), org.jbpm.ruleflow.core.WorkflowElementIdentifierFactory.fromExternalFormat("EndEvent_Rejected"), "_EDC28D17-B9C1-4D1A-83D6-83B49EFD6DF1");
        factory.validate();
        return factory.getProcess();
    }
}
