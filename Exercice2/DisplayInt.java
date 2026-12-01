import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Exercice 2 - Interface distante DisplayInt déclarant les 4 opérations arithmétiques.
 */
public interface DisplayInt extends Remote {
    double somme(double a, double b) throws RemoteException;

    double difference(double a, double b) throws RemoteException;

    double produit(double a, double b) throws RemoteException;

    double division(double a, double b) throws RemoteException;
}
