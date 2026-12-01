import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;

/**
 * Exercice 3 - Serveur RMI HelloServer implémentant l'interface Hello.
 */
public class HelloServer extends UnicastRemoteObject implements Hello {

    public HelloServer() throws RemoteException {
        super();
    }

    @Override
    public String sayHello() throws RemoteException {
        return "Hello World!";
    }

    public static void main(String[] args) {
        try {
            // Remarque Java 17/21 : SecurityManager est déprécié (JEP 411) ;
            // le serveur démarre le registre sur 1099 s'il n'est pas déjà actif.
            try {
                LocateRegistry.createRegistry(1099);
            } catch (Exception ignored) {
            }

            HelloServer obj = new HelloServer();
            Naming.rebind("//localhost/HelloServer", obj);
            System.out.println("HelloServer enregistré dans le registre RMI (//localhost/HelloServer).");
        } catch (Exception e) {
            System.err.println("Erreur HelloServer : " + e.toString());
        }
    }
}
