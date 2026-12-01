import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Exercice 4 - Serveur RMI EventLoggerServer implémentant eEventLogger.
 * Conserve la liste des événements notés par les clients distants.
 */
public class EventLoggerServer extends UnicastRemoteObject implements eEventLogger {

    private final List<String> evenements = new ArrayList<>();
    private final DateTimeFormatter formatHeure = DateTimeFormatter.ofPattern("HH:mm:ss");

    public EventLoggerServer() throws RemoteException {
        super();
    }

    @Override
    public synchronized void makeNote(String note) throws RemoteException {
        if (note == null || note.trim().isEmpty()) {
            return;
        }
        String entree = "[" + LocalTime.now().format(formatHeure) + "] " + note.trim();
        evenements.add(entree);
        System.out.println("Nouvel événement enregistré : " + entree);
    }

    @Override
    public synchronized String getList() throws RemoteException {
        if (evenements.isEmpty()) {
            return "(Aucun événement enregistré)";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < evenements.size(); i++) {
            sb.append(i + 1).append(". ").append(evenements.get(i)).append("\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        try {
            try {
                LocateRegistry.createRegistry(1099);
            } catch (Exception ignored) {
            }

            EventLoggerServer serveur = new EventLoggerServer();
            Naming.rebind("//localhost/EventLogger", serveur);
            System.out.println("Serveur EventLogger prêt (//localhost/EventLogger)...");
        } catch (Exception e) {
            System.err.println("Erreur EventLoggerServer : " + e.toString());
        }
    }
}
