# 2022_assignment3_SpringApp

# Installazione
Per eseguire l'applicazione, è stato utilizzato Eclipse, con JDK 17. 
Per installarlo andare su File>Open project from fyle system, ed selezionare ManagementWebApp. Cliccare col tasto destro sulla cartella del progetto, andare alla voce Maven, e cliccare su Update Project. Una volta concluso il caricamento, nel caso si provasse ad avviare l'applicazione Spring nel primo package, denominata MwaApplication, come una "Java Application" e Spring generasse un'errore dicendo che non è stato definito un url per il database, cosa che invece è presente all'interno del file application.properties, riavviare Eclipse, successivamente selezionare il file src>main>resources>application.properties, modificare il file (ad esempio aggiungere un commento), successivamente andare nel primo package ed avviare MwaApplication come una "Java Application".

# Guida
Prima di tutto collegarsi alla url: <a href="localhost:8080">localhost:8080</a>, da qui sarà possibile loggarsi per poi accedere alla applicazione.
Gli utenti disponibili e le relative password sono:

|Ruolo |Email |Password |
|------|------|---------|
|DirectorOfProjectManager|m.rossi@gmail.com|assignment3|
|ProjectManager|j.black@gmail.com|assignment3|
|ProjectManager|g.anteghini@gmail.com|assignment3|
|MembroTeam|m.bianchi@gmail.com|assignment3|
|MembroTeam|l.calarco@gmail.com|assignment3|
|MembroTeam|g.corti@gmail.com|assignment3|
|      |      |         |

## Home
Dalla schermata "Home" è possibile visitare le varie pagine messe a disposizione dell'app. Queste sono:
- E-mail
- Progetto
- Account

In base a quale bottone si premerà si aprirà una pagina diversa.
## E-Mail
Nella pagina "E-Mail" è possibile:
- vedere tutte le e-mail ricevute dall'utente attualmente loggato;
- vedere tutte le e-mail già inviate cliccando sul tasto "Inviate", posto a destra del titolo della pagina;
- creare e poi inviare una nuova mail cliccando il tasto "+";

inoltre, ogni qual volta è visibile una e-mail, è possibile cliccarci sopra per aprire una pagina in cui è possibile visualizzare nel dettaglio la e-mail.

## Progetti
In questa pagina è possibile vedere i progetti ai quali si è assegnati. Nel caso in cui l'utente che si è loggato è un "DirectorOfProjectManager" allora saranno visibili tutti i progetti possibili, altrimenti verranno visualizzati i progetti a cui l'utente è collegato.
Da qui è possibile cliccare sul nome di un progetto per aprire la pagina "DettaglioProgetto" che conterrà tutte le informazioni del progetto.
Se si è un "DirectorOfProjectManager" è possibile creare un nuovo progetto cliccando sul tasto "+" e compilando il form che apparirà nella nuova pagina.
E' poi possibile ricercare un determinato progetto cliccando sulla lente d'ingrandimento; questo aprirà un form in cui sarà possibile selezionare il campo su cui effetturare la ricerca e poi il valore da ricercare.

### Dettaglio Progetto
Questa pagina è accessibile cliccando sul nome del progetto dalla pagina "Progetti". Qui sono visibili tutte le informazioni relative al progetto ed è possibile eliminare il progetto aperto cliccando sul tasto "-".
Nel caso in cui il progetto non è in stato "Concluso" e l'utente loggato è o un "ProjectManager", o un "DirectorOfProjectManager", è possibile sia modificare i dati visibili, sia aggiungere i membri team al progetto.
Una volta modificato i dati del progetto è possibile salvare le modifiche cliccando sul tasto salva. 

## Account
In questa pagina sono visualizzabili le informazioni dell'utente attualmente loggato, inoltre è possibile modificare: nome, cognome, e-mail e password, cliccando sul tasto modifica e successivamente il tasto salva dopo aver modificato i campi.