package com.esercitazione.expense;

import com.esercitazione.expense.ExpenseApprovalModel;

public class ExpenseApprovalProcessInstance extends org.kie.kogito.process.impl.AbstractProcessInstance<ExpenseApprovalModel> {

    public ExpenseApprovalProcessInstance(com.esercitazione.expense.ExpenseApprovalProcess process, ExpenseApprovalModel value, org.kie.api.runtime.process.ProcessRuntime processRuntime) {
        super(process, value, processRuntime);
    }

    public ExpenseApprovalProcessInstance(com.esercitazione.expense.ExpenseApprovalProcess process, ExpenseApprovalModel value, java.lang.String businessKey, org.kie.api.runtime.process.ProcessRuntime processRuntime) {
        super(process, value, businessKey, processRuntime);
    }

    public ExpenseApprovalProcessInstance(com.esercitazione.expense.ExpenseApprovalProcess process, ExpenseApprovalModel value, org.kie.api.runtime.process.ProcessRuntime processRuntime, org.kie.api.runtime.process.WorkflowProcessInstance wpi) {
        super(process, value, processRuntime, wpi);
    }

    public ExpenseApprovalProcessInstance(com.esercitazione.expense.ExpenseApprovalProcess process, ExpenseApprovalModel value, org.kie.api.runtime.process.WorkflowProcessInstance wpi) {
        super(process, value, wpi);
    }

    public ExpenseApprovalProcessInstance(com.esercitazione.expense.ExpenseApprovalProcess process, ExpenseApprovalModel value, java.lang.String businessKey, org.kie.api.runtime.process.ProcessRuntime processRuntime, org.kie.kogito.correlation.CompositeCorrelation correlation) {
        super(process, value, businessKey, processRuntime, correlation);
    }

    protected java.util.Map<String, Object> bind(ExpenseApprovalModel variables) {
        if (null != variables)
            return variables.toMap();
        else
            return new java.util.HashMap();
    }

    protected void unbind(ExpenseApprovalModel variables, java.util.Map<String, Object> vmap) {
        variables.fromMap(this.id(), vmap);
    }
}
