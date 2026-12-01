import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Exercice 5 - Serveur de discussion basé sur Java RMI.
 * Maintient la liste des clients distants enregistrés et diffuse chaque message à tous.
 */
public class ChatServer extends UnicastRemoteObject implements ChatServerInterface {

    private final List<ChatClientInterface> clients = new CopyOnWriteArrayList<>();

    public ChatServer() throws RemoteException {
        super();
    }

    @Override
    public void enregistrerClient(ChatClientInterface client) throws RemoteException {
        clients.add(client);
        String annonce = "*** " + client.getNom() + " a rejoint le chat ***";
        System.out.println(annonce);
        diffuserTexteBrut(annonce);
    }

    @Override
    public void diffuserMessage(String nomClient, String message) throws RemoteException {
        String ligne = "[" + nomClient + "] : " + message;
        System.out.println(ligne);
        diffuserTexteBrut(ligne);
    }

    @Override
    public void deconnecterClient(ChatClientInterface client) throws RemoteException {
        if (clients.remove(client)) {
            String annonce = "*** " + client.getNom() + " a quitté le chat ***";
            System.out.println(annonce);
            diffuserTexteBrut(annonce);
        }
    }

    private void diffuserTexteBrut(String texte) {
        for (ChatClientInterface c : clients) {
            try {
                c.recevoirMessage(texte);
            } catch (RemoteException e) {
                // Nettoie automatiquement un client devenu injoignable
                clients.remove(c);
            }
        }
    }

    public static void main(String[] args) {
        try {
            try {
                LocateRegistry.createRegistry(1099);
            } catch (Exception ignored) {
            }

            ChatServer serveur = new ChatServer();
            Naming.rebind("//localhost/ChatServer", serveur);
            System.out.println("Serveur Chat RMI prêt (//localhost/ChatServer)...");
        } catch (Exception e) {
            System.err.println("Erreur ChatServer : " + e.toString());
        }
    }
}
