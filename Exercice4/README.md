# Exercice 4 : Enregistreur d'événements distribué (Java RMI + Applet)

## Fichiers
- `eEventLogger.java` : interface distante déclarant `makeNote(String note)` et `getList()`
- `EventLoggerServer.java` : serveur stockant les événements horodatés dans une liste synchronisée
- `EventLoggerApplet.java` : applet en deux parties (saisie via `makeNote` + affichage via `getList`), exécutable dans une `Frame` sous Java 21 ou en CLI (`--add` / `--list`)
- `EventLogger.html` : descripteur HTML d'applet

## Commandes
Voir [commande.txt](commande.txt).
