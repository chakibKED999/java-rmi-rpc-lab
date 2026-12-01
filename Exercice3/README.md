# Exercice 3 : Programme Hello World distribué (Java RMI + Applet)

## Fichiers
- `Hello.java` : interface distante exposant `String sayHello() throws RemoteException`
- `HelloServer.java` : implémentation `UnicastRemoteObject` enregistrée sous `//localhost/HelloServer`
- `HelloClient.java` : client héritant de `java.applet.Applet` qui appelle `sayHello()` et affiche `"Hello World!"`
- `Hello.html` : descripteur HTML d'applet (pour anciens navigateurs / `appletviewer`)

## Exécution sous Java 21
`appletviewer` ayant été supprimé depuis JDK 11, `HelloClient` fournit une méthode `main()` qui charge l'applet dans une fenêtre `java.awt.Frame` (ou en mode texte avec `--console`).

## Commandes
Voir [commande.txt](commande.txt).
