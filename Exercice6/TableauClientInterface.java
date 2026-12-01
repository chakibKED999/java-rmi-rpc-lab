import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Exercice 6 - Interface de callback distante du client tableau blanc.
 */
public interface TableauClientInterface extends Remote {
    void recevoirTrait(Trait trait) throws RemoteException;

    void effacerTableau() throws RemoteException;
}
