import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Exercice 5 - Interface de callback distante du client de chat.
 */
public interface ChatClientInterface extends Remote {
    void recevoirMessage(String message) throws RemoteException;

    String getNom() throws RemoteException;
}
