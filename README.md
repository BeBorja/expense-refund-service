\# Expense Refund Service (Esercizio - Valeriano Teducci)



Questo progetto implementa un sistema backend completo per la gestione e l'approvazione delle richieste di rimborso spese aziendali. L'applicazione è sviluppata in \*\*Java\*\* utilizzando il framework \*\*Quarkus\*\*, con il motore \*\*Kogito\*\* per l'orchestrazione del workflow BPMN2 e \*\*Hibernate ORM con Panache\*\* per la persistenza dei dati su un database \*\*H2\*\* relazionale in memoria.



Il sistema garantisce la tracciabilità end-to-end: un dipendente sottomette una richiesta di rimborso, i dati vengono validati a livello REST, viene istanziato un processo Kogito dedicato e un manager esprime l'approvazione o il rifiuto finale modificando lo stato a database.



\---



\## 📊 Il Flusso BPMN2 del Processo



Il ciclo di vita di ogni singola richiesta di rimborso segue rigidamente il workflow modellato nel file BPMN2 del motore Kogito:



`Start` ➡️ `Validate Expense Request (Service Task)` ➡️ `Manager Approval (User Task)` ➡️ `Gateway Scelta`

\* 🟢 \*\*Ramo True (Approvata):\*\* `Mark Expense Approved (Service Task)` ➡️ `End`

\* 🔴 \*\*Ramo False (Rifiutata):\*\* `Mark Expense Rejected (Service Task)` ➡️ `End`



Ogni richiesta inserita a database genera e memorizza una propria `processInstanceId` per l'orchestrazione asincrona dei task umani.



\---



\## ⚙️ Architettura del Codice e Componenti Java



Il progetto segue un'architettura a strati pulita per disaccoppiare la logica di business dalla persistenza e dall'esposizione REST:

\* \*\*`ExpenseResource` (Controller REST):\*\* Espone gli endpoint pubblici custom di facciata (`/expense-requests`), isolando il client dagli endpoint nativi e grezzi generati automaticamente da Kogito.

\* \*\*`CreateExpenseDTO` \& `ExpenseResponseDTO`:\*\* Strutture dati dedicate allo scambio dati. Il DTO di ingresso applica la Bean Validation (`jakarta.validation.constraints`) per bloccare i dati errati prima dell'elaborazione.

\* \*\*`ExpenseRequest` (Entity JPA):\*\* Mappa la tabella su DB H2 applicando i vincoli relazionali di integrità (`nullable = false`, lunghezze massime dei `VARCHAR`) e gestisce le date di audit tramite i listener `@PrePersist` e `@PreUpdate`.

\* \*\*`ExpenseService` (Service Layer):\*\* Coordina la persistenza dei dati e l'aggiornamento degli stati in concomitanza con l'avanzamento dei nodi del workflow.



\---



\## 🛠️ Come Avviare l'Applicazione



\### Prerequisiti

\* Java 17 o superiore

\* Maven 3.8.x o superiore



\### 1. Avvio in Modalità Sviluppo (Dev Mode)

Per avviare l'applicazione in modalità live-coding (il server si aggiorna automaticamente a ogni modifica del codice), esegui dal terminale:

```bash

./mvnw quarkus:dev



2\. Eseguire la Suite di Test JUnit 5

I test di integrazione integrati con REST-Assured validano il comportamento del controller (creazione andata a buon fine con stato iniziale PENDING\_APPROVAL) e l'attivazione della validazione sui vincoli (es. rifiuto di importi negativi). Per lanciarli:



Bash

./mvnw clean test



📇 Flusso delle API ed Esempi di Chiamate (Postman)

La collezione Postman è configurata per essere completamente dinamica. Sfruttando gli script di Post-response (pm.environment.set), gli ID di processo e di task vengono passati automaticamente tra una chiamata e l'altra, eliminando la necessità di operazioni manuali di copia-incolla.



Step 1: Creazione Richiesta Rimborso Spese

Invia i dati della trasferta. L'importo viene validato all'ingresso (@Positive). Se i controlli passano, il record viene salvato sul DB in stato PENDING\_APPROVAL.



Metodo: POST



URL: http://localhost:8080/expense-requests



Body (JSON):



JSON

{

&#x20; "employeeId": 1,

&#x20; "amount": 250.50,

&#x20; "description": "Trasferta tecnica di sviluppo"

}



Step 2: Recupero Task Attivo Dipendente (Kogito)

Interroga il motore Kogito per estrarre l'ID del primo task umano (SendRequestTask) associato all'istanza corrente del processo.



Metodo: GET



URL: http://localhost:8080/expenseApproval/{{process\_instance\_id}}/tasks?group=employee



Step 3: Avanzamento Richiesta (SendRequestTask)

Invia formalmente la richiesta al manager per l'approvazione, consumando il task dell'impiegato tramite gli ID dinamici memorizzati nell'ambiente.



Metodo: POST



URL: http://localhost:8080/expenseApproval/{{process\_instance\_id}}/SendRequestTask/{{task\_id}}?group=employee



Body (JSON):



JSON

{

&#x20; "employeeId": 1,

&#x20; "amount": 250.50,

&#x20; "description": "Trasferta tecnica di sviluppo"

}



Step 4: Recupero Task Attivo Manager (Kogito)

Estrae l'ID del compito assegnato al gruppo dei manager (ManagerApprovalTask). Lo script Postman cattura la risposta e sovrascrive istantaneamente la variabile globale {{task\_id}}.



Metodo: GET



URL: http://localhost:8080/expenseApproval/{{process\_instance\_id}}/tasks?group=manager



Step 5: Decisione Finale del Manager (Approvazione/Rifiuto)

Il manager esprime il verdetto finale inviando il DecisionDTO. Il motore Kogito valuta il flag booleano nel gateway e direziona il flusso, aggiornando in modo definitivo lo stato della tabella a database in APPROVED o REJECTED.



Metodo: POST



URL: http://localhost:8080/expenseApproval/{{process\_instance\_id}}/ManagerApprovalTask/{{task\_id}}?group=manager



Body (JSON):



JSON

{

&#x20; "approved": true,

&#x20; "managerComment": "Spesa coerente con le policy aziendali. Approvata."

}

Chiamata Extra: Consultazione Stato Richiesta (Verifica DB)

Endpoint custom per leggere in qualsiasi momento lo stato aggiornato della richiesta direttamente dal database, bypassando i nodi del workflow.



Metodo: GET



URL: http://localhost:8080/expense-requests/{id}

