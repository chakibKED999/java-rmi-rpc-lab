# TP4 : Appel de procédure distante — Java RMI (`M2 IV`)

Ce dossier contient l'implémentation complète des **6 exercices** du TP4 sur les objets distribués et l'appel de procédure distante (**Java RMI**), selon l'énoncé [Tp4 rmi.pdf](Tp4%20rmi.pdf).

## Organisation des dossiers

| Dossier | Sujet | Fichiers principaux | Commandes |
| --- | --- | --- | --- |
| **[Exercice1/](Exercice1/)** | Gestion de compte bancaire | `CompteInterface.java`, `Compte.java`, `Serveur.java`, `Client.java`, `fichier.policy` | [commande.txt](Exercice1/commande.txt) |
| **[Exercice2/](Exercice2/)** | Opérations arithmétiques | `DisplayInt.java`, `Impl.java`, `Serveur.java`, `Client.java` | [commande.txt](Exercice2/commande.txt) |
| **[Exercice3/](Exercice3/)** | Hello World distribué (RMI + Applet) | `Hello.java`, `HelloServer.java`, `HelloClient.java`, `Hello.html` | [commande.txt](Exercice3/commande.txt) |
| **[Exercice4/](Exercice4/)** | Enregistreur d'événements distribué | `eEventLogger.java`, `EventLoggerServer.java`, `EventLoggerApplet.java` | [commande.txt](Exercice4/commande.txt) |
| **[Exercice5/](Exercice5/)** | Système de chat distribué (callbacks RMI) | `ChatServerInterface.java`, `ChatClientInterface.java`, `ChatServer.java`, `ChatClient.java` | [commande.txt](Exercice5/commande.txt) |
| **[Exercice6/](Exercice6/)** | Tableau blanc distribué collaboratif | `Trait.java`, `TableauServerInterface.java`, `TableauClientInterface.java`, `TableauServer.java`, `TableauClient.java` | [commande.txt](Exercice6/commande.txt) |

## Notes importantes pour Java 17 / Java 21
1. **`rmic` (Exercice 2) :** L'outil `rmic` a été supprimé depuis JDK 15 ; depuis Java 5, les *stubs* RMI sont générés dynamiquement à l'exécution par `UnicastRemoteObject`.
2. **`RMISecurityManager` / `SecurityManager` (Exercices 1 & 3) :** Déprécié (JEP 411) et bloqué par défaut depuis Java 17/21 sans `-Djava.security.manager=allow`. Les programmes fonctionnent directement sur le classpath local et conservent `fichier.policy` à titre pédagogique.
3. **Applets (Exercices 3 & 4) :** `appletviewer` ayant été supprimé depuis JDK 11, chaque applet (`HelloClient`, `EventLoggerApplet`) hérite de `java.applet.Applet` tout en incluant une méthode `main` qui l'affiche dans une fenêtre `Frame` exécutable directement via `java`.
4. **Registre RMI (`rmiregistry`) :** Chaque serveur se connecte au `rmiregistry` (port `1099`) s'il est déjà démarré dans `bin/`, ou crée automatiquement un registre intégré via `LocateRegistry.createRegistry(1099)` dans le cas contraire.
