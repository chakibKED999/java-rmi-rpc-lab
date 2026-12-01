import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Exercice 5 - Interface distante du serveur de chat RMI.
 */
public interface ChatServerInterface extends Remote {
    void enregistrerClient(ChatClientInterface client) throws RemoteException;

    void diffuserMessage(String nomClient, String message) throws RemoteException;

    void deconnecterClient(ChatClientInterface client) throws RemoteException;
}
