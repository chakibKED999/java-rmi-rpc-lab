import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Exercice 3 - Interface d'accès distant Hello.
 */
public interface Hello extends Remote {
    String sayHello() throws RemoteException;
}
