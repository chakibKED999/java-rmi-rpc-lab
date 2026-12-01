import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

/**
 * Exercice 2 - Serveur RMI liant l'objet arithmétique Impl dans le registre RMI.
 */
public class Serveur {

    public static void main(String[] args) {
        try {
            try {
                LocateRegistry.createRegistry(1099);
            } catch (Exception ignored) {
            }

            Impl obj = new Impl();
            Naming.rebind("//localhost/Calculatrice", obj);
            System.out.println("Serveur Arithmétique RMI prêt (//localhost/Calculatrice)...");
        } catch (Exception e) {
            System.err.println("Erreur serveur : " + e.toString());
        }
    }
}
