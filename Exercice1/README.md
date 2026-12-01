# Exercice 1 : Gestion de compte (Java RMI)

## Fichiers
- `CompteInterface.java` : interface distante (`debiter`, `crediter`, `lire_solde`)
- `Compte.java` : implémentation `UnicastRemoteObject` initialisée avec un solde de `15.50` euros
- `Serveur.java` : enregistre l'objet distant sous `//localhost/CompteCourant`
- `Client.java` : crédite (`1`) ou débite (`2`) le compte distant via `Naming.lookup`
- `fichier.policy` : politique de sécurité autorisant l'accès RMI (`java.security.AllPermission`)

## Remarque sur `RMISecurityManager` (Java 17 / Java 21)
Dans l'énoncé initial (écrit pour d'anciennes versions du JDK), `Client.java` appelait `System.setSecurityManager(new RMISecurityManager())`. Depuis Java 17 (JEP 411) et sous Java 21, `SecurityManager` est déprécié pour suppression et lève `UnsupportedOperationException` sans l'option `-Djava.security.manager=allow`. L'appel obsolète est donc commenté pour garantir une exécution directe sous Java 21, tout en conservant `fichier.policy` pour `rmiregistry`.

## Commandes
Voir [commande.txt](commande.txt).
