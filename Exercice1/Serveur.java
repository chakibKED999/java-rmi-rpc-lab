import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

/**
 * Exercice 1 - Serveur RMI enregistrant l'objet CompteCourant auprès du registre RMI.
 */
public class Serveur {

    public static void main(String[] args) {
        try {
            // Démarre le registre sur 1099 s'il n'est pas déjà lancé (rmiregistry externe)
            try {
                LocateRegistry.createRegistry(1099);
            } catch (Exception ignored) {
            }

            System.out.println("Serveur : Construction de l'implémentation");
            Compte cpt = new Compte(15.50);

            Naming.rebind("//localhost/CompteCourant", cpt);
            System.out.println("Objet Compte enregistré dans RMIregistry");
            System.out.println("Attente des invocations des clients ");
        } catch (Exception e) {
            System.out.println("Erreur de liaison de l'objet Compte");
            System.out.println(e.toString());
        }
    } // fin du main
} // fin de la classe
