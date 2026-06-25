package org.kie.kogito.handlers;

import org.kie.kogito.internal.process.workitem.WorkItemExecutionException;

@jakarta.enterprise.context.ApplicationScoped()
public class ExpenseService_setApproved__E4FC4AFC_6231_47D0_962D_DCE4562DB124_Handler extends org.kie.kogito.process.workitems.impl.DefaultKogitoWorkItemHandler {

    com.esercitazione.expense.service.ExpenseService service;

    public ExpenseService_setApproved__E4FC4AFC_6231_47D0_962D_DCE4562DB124_Handler() {
        this(new com.esercitazione.expense.service.ExpenseService());
    }

    @jakarta.inject.Inject()
    public ExpenseService_setApproved__E4FC4AFC_6231_47D0_962D_DCE4562DB124_Handler(com.esercitazione.expense.service.ExpenseService service) {
        this.service = service;
    }

    public java.util.Optional<org.kie.kogito.internal.process.workitem.WorkItemTransition> activateWorkItemHandler(org.kie.kogito.internal.process.workitem.KogitoWorkItemManager workItemManager, org.kie.kogito.internal.process.workitem.KogitoWorkItemHandler workItemHandler, org.kie.kogito.internal.process.workitem.KogitoWorkItem workItem, org.kie.kogito.internal.process.workitem.WorkItemTransition transition) {
        java.util.Map<java.lang.String, java.lang.Object> result;
        service.setApproved((java.lang.Long) workItem.getParameter("id"), (java.lang.String) workItem.getParameter("comment"));
        result = java.util.Collections.emptyMap();
        return java.util.Optional.of(this.workItemLifeCycle.newTransition("complete", workItem.getPhaseStatus(), result));
    }

    public java.util.Optional<org.kie.kogito.internal.process.workitem.WorkItemTransition> abortWorkItemHandler(org.kie.kogito.internal.process.workitem.KogitoWorkItemManager workItemManager, org.kie.kogito.internal.process.workitem.KogitoWorkItemHandler workItemHandler, org.kie.kogito.internal.process.workitem.KogitoWorkItem workItem, org.kie.kogito.internal.process.workitem.WorkItemTransition transition) {
        return java.util.Optional.empty();
    }

    public String getName() {
        return "com.esercitazione.expense.service.ExpenseService_setApproved__E4FC4AFC_6231_47D0_962D_DCE4562DB124_Handler";
    }
}
