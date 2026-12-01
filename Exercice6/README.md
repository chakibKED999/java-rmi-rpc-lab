# Exercice 6 : Tableau blanc distribué basé sur Java RMI

## Architecture
- `Trait.java` : objet `Serializable` représentant un segment tracé (`x1, y1, x2, y2`, couleur RGB, épaisseur).
- `TableauServerInterface.java` / `TableauServer.java` : conserve l'historique complet des traits et diffuse en temps réel chaque nouveau tracé ou effacement vers tous les clients connectés.
- `TableauClientInterface.java` / `TableauClient.java` : fenêtre Swing interactive permettant de dessiner à la souris avec plusieurs couleurs et d'effacer le tableau partagé ; un nouveau client reçoit automatiquement l'historique déjà dessiné.

## Commandes
Voir [commande.txt](commande.txt).
