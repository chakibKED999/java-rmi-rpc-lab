# Exercice 5 : Système de chat distribué basé sur Java RMI

## Architecture (Callbacks RMI)
- `ChatServerInterface.java` / `ChatServer.java` : enregistre les clients distants et rediffuse chaque message à tous les participants.
- `ChatClientInterface.java` / `ChatClient.java` : chaque client s'exporte comme objet distant (`UnicastRemoteObject`) pour recevoir les messages en temps réel (`recevoirMessage`) et les afficher dans sa fenêtre de texte avec le nom de l'expéditeur.

Un mode ligne de commande (`--cli <Nom>`) est également disponible pour tester deux clients dans deux terminaux sans interface graphique.

## Commandes
Voir [commande.txt](commande.txt).
