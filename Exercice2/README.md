# Exercice 2 : Opérations arithmétiques via Java RMI

## Fichiers
- `DisplayInt.java` : interface distante déclarant `somme`, `difference`, `produit`, `division`
- `Impl.java` : implémentation étendant `UnicastRemoteObject`
- `Serveur.java` : enregistre `Impl` sous `//localhost/Calculatrice`
- `Client.java` : client interactif (ou par arguments `<op> <a> <b>`) utilisant `Naming.lookup`

## Remarque sur l'étape 7 (`rmic Impl`)
L'énoncé mentionne la génération de *stub/skeleton* avec `rmic Impl`. Depuis Java 5, les *stubs* sont générés **dynamiquement** à l'exécution par `UnicastRemoteObject`, et l'outil `rmic` a été supprimé à partir de **JDK 15** (donc absent sous Java 21). Aucune étape `rmic` n'est nécessaire après `javac`.

## Commandes
Voir [commande.txt](commande.txt).
