import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Exercice 2 - Classe Impl implémentant les opérations arithmétiques distantes.
 */
public class Impl extends UnicastRemoteObject implements DisplayInt {

    public Impl() throws RemoteException {
        super();
    }

    @Override
    public double somme(double a, double b) throws RemoteException {
        return a + b;
    }

    @Override
    public double difference(double a, double b) throws RemoteException {
        return a - b;
    }

    @Override
    public double produit(double a, double b) throws RemoteException {
        return a * b;
    }

    @Override
    public double division(double a, double b) throws RemoteException {
        if (b == 0) {
            throw new ArithmeticException("Division par zéro impossible.");
        }
        return a / b;
    }
}
