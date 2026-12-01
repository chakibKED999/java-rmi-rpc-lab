import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * Exercice 6 - Interface distante du serveur tableau blanc distribué.
 */
public interface TableauServerInterface extends Remote {
    List<Trait> enregistrerClient(TableauClientInterface client) throws RemoteException;

    void diffuserTrait(Trait trait) throws RemoteException;

    void effacerTout() throws RemoteException;

    void deconnecterClient(TableauClientInterface client) throws RemoteException;
}
