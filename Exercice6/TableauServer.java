import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Exercice 6 - Serveur RMI du tableau blanc distribué.
 * Conserve l'historique des traits et synchronise tous les clients connectés en temps réel.
 */
public class TableauServer extends UnicastRemoteObject implements TableauServerInterface {

    private final List<TableauClientInterface> clients = new CopyOnWriteArrayList<>();
    private final List<Trait> historique = new ArrayList<>();

    public TableauServer() throws RemoteException {
        super();
    }

    @Override
    public synchronized List<Trait> enregistrerClient(TableauClientInterface client) throws RemoteException {
        clients.add(client);
        System.out.println("Nouveau client connecté au tableau blanc (total : " + clients.size() + ")");
        return new ArrayList<>(historique);
    }

    @Override
    public void diffuserTrait(Trait trait) throws RemoteException {
        synchronized (this) {
            historique.add(trait);
        }
        for (TableauClientInterface c : clients) {
            try {
                c.recevoirTrait(trait);
            } catch (RemoteException e) {
                clients.remove(c);
            }
        }
    }

    @Override
    public void effacerTout() throws RemoteException {
        synchronized (this) {
            historique.clear();
        }
        System.out.println("Tableau blanc effacé par un client.");
        for (TableauClientInterface c : clients) {
            try {
                c.effacerTableau();
            } catch (RemoteException e) {
                clients.remove(c);
            }
        }
    }

    @Override
    public void deconnecterClient(TableauClientInterface client) throws RemoteException {
        clients.remove(client);
        System.out.println("Client déconnecté du tableau blanc (restants : " + clients.size() + ")");
    }

    public static void main(String[] args) {
        try {
            try {
                LocateRegistry.createRegistry(1099);
            } catch (Exception ignored) {
            }

            TableauServer serveur = new TableauServer();
            Naming.rebind("//localhost/TableauBlanc", serveur);
            System.out.println("Serveur Tableau Blanc RMI prêt (//localhost/TableauBlanc)...");
        } catch (Exception e) {
            System.err.println("Erreur TableauServer : " + e.toString());
        }
    }
}
