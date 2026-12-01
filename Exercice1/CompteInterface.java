import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Exercice 1 - Interface distante de gestion d'un compte bancaire.
 */
public interface CompteInterface extends Remote {
    void debiter(double montant) throws RemoteException;

    void crediter(double montant) throws RemoteException;

    double lire_solde() throws RemoteException;
}
