import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Exercice 4 - Interface distante eEventLogger.
 */
public interface eEventLogger extends Remote {
    void makeNote(String note) throws RemoteException;

    String getList() throws RemoteException;
}
