package org.kie.kogito.handlers;

import org.kie.kogito.internal.process.workitem.WorkItemExecutionException;

@jakarta.enterprise.context.ApplicationScoped()
public class ExpenseService_setPending__020CE087_D3B9_48ED_8F6F_0A336553F714_Handler extends org.kie.kogito.process.workitems.impl.DefaultKogitoWorkItemHandler {

    com.esercitazione.expense.service.ExpenseService service;

    public ExpenseService_setPending__020CE087_D3B9_48ED_8F6F_0A336553F714_Handler() {
        this(new com.esercitazione.expense.service.ExpenseService());
    }

    @jakarta.inject.Inject()
    public ExpenseService_setPending__020CE087_D3B9_48ED_8F6F_0A336553F714_Handler(com.esercitazione.expense.service.ExpenseService service) {
        this.service = service;
    }

    public java.util.Optional<org.kie.kogito.internal.process.workitem.WorkItemTransition> activateWorkItemHandler(org.kie.kogito.internal.process.workitem.KogitoWorkItemManager workItemManager, org.kie.kogito.internal.process.workitem.KogitoWorkItemHandler workItemHandler, org.kie.kogito.internal.process.workitem.KogitoWorkItem workItem, org.kie.kogito.internal.process.workitem.WorkItemTransition transition) {
        java.util.Map<java.lang.String, java.lang.Object> result;
        result = java.util.Collections.singletonMap("expenseRequestId", service.setPending((java.lang.Long) workItem.getParameter("employeeId"), (java.lang.Float) workItem.getParameter("amount"), (java.lang.String) workItem.getParameter("description")));
        return java.util.Optional.of(this.workItemLifeCycle.newTransition("complete", workItem.getPhaseStatus(), result));
    }

    public java.util.Optional<org.kie.kogito.internal.process.workitem.WorkItemTransition> abortWorkItemHandler(org.kie.kogito.internal.process.workitem.KogitoWorkItemManager workItemManager, org.kie.kogito.internal.process.workitem.KogitoWorkItemHandler workItemHandler, org.kie.kogito.internal.process.workitem.KogitoWorkItem workItem, org.kie.kogito.internal.process.workitem.WorkItemTransition transition) {
        return java.util.Optional.empty();
    }

    public String getName() {
        return "com.esercitazione.expense.service.ExpenseService_setPending__020CE087_D3B9_48ED_8F6F_0A336553F714_Handler";
    }
}
