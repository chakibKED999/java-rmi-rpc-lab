import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Exercice 1 - Implémentation de l'objet distant Compte.
 */
public class Compte extends UnicastRemoteObject implements CompteInterface {

    private double solde;

    public Compte(double s) throws RemoteException {
        super();
        solde = s;
    }

    @Override
    public synchronized void crediter(double montant) throws RemoteException {
        solde = solde + montant;
    }

    @Override
    public synchronized void debiter(double montant) throws RemoteException {
        solde = solde - montant;
    }

    @Override
    public synchronized double lire_solde() throws RemoteException {
        return solde;
    }
}
