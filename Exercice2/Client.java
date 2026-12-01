import java.rmi.Naming;
import java.util.Scanner;

/**
 * Exercice 2 - Client RMI appelant les opérations arithmétiques (somme, différence, produit, division).
 * Usage interactif : java Client
 * Usage direct     : java Client <op:1..4> <a> <b>
 */
public class Client {

    public static void main(String[] args) {
        try {
            DisplayInt calc = (DisplayInt) Naming.lookup("//localhost/Calculatrice");

            if (args.length == 3) {
                int choix = Integer.parseInt(args[0]);
                double a = Double.parseDouble(args[1]);
                double b = Double.parseDouble(args[2]);
                executerOperation(calc, choix, a, b);
                return;
            }

            try (Scanner sc = new Scanner(System.in)) {
                while (true) {
                    System.out.println("\n=== Calculatrice distante RMI ===");
                    System.out.println("1. Somme");
                    System.out.println("2. Différence");
                    System.out.println("3. Produit");
                    System.out.println("4. Division");
                    System.out.println("0. Quitter");
                    System.out.print("Choix : ");
                    int choix = sc.nextInt();
                    if (choix == 0) {
                        break;
                    }
                    System.out.print("Premier nombre  : ");
                    double a = sc.nextDouble();
                    System.out.print("Deuxième nombre : ");
                    double b = sc.nextDouble();
                    executerOperation(calc, choix, a, b);
                }
            }
        } catch (Exception e) {
            System.err.println("Erreur client : " + e.toString());
        }
    }

    private static void executerOperation(DisplayInt calc, int choix, double a, double b) throws Exception {
        switch (choix) {
            case 1:
                System.out.println(a + " + " + b + " = " + calc.somme(a, b));
                break;
            case 2:
                System.out.println(a + " - " + b + " = " + calc.difference(a, b));
                break;
            case 3:
                System.out.println(a + " * " + b + " = " + calc.produit(a, b));
                break;
            case 4:
                try {
                    System.out.println(a + " / " + b + " = " + calc.division(a, b));
                } catch (Exception e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
                break;
            default:
                System.out.println("Opération invalide.");
        }
    }
}
