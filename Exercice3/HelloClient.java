import java.applet.Applet;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.rmi.Naming;

/**
 * Exercice 3 - Applet client HelloClient appelant sayHello() sur HelloServer via RMI.
 * Inclut une méthode main() pour exécuter l'applet directement dans une fenêtre sous Java 21
 * (appletviewer ayant été supprimé depuis JDK 11), ainsi qu'une option --console.
 */
@SuppressWarnings({"deprecation", "removal"})
public class HelloClient extends Applet {

    private String message = "Connexion à HelloServer...";
    private String hote = "localhost";

    @Override
    public void init() {
        String paramHote = null;
        try {
            if (getAppletContext() != null) {
                paramHote = getParameter("host");
            }
        } catch (Exception ignored) {
        }
        if (paramHote != null && !paramHote.isEmpty()) {
            hote = paramHote;
        }

        try {
            Hello obj = (Hello) Naming.lookup("//" + hote + "/HelloServer");
            message = obj.sayHello();
            System.out.println("Message reçu de HelloServer : " + message);
        } catch (Exception e) {
            message = "Erreur RMI : " + e.getMessage();
            System.err.println(message);
        }
    }

    @Override
    public void paint(Graphics g) {
        g.setFont(new Font("SansSerif", Font.BOLD, 20));
        g.drawString(message, 40, 70);
    }

    public static void main(String[] args) {
        if (args.length > 0 && "--console".equals(args[0])) {
            String host = (args.length > 1) ? args[1] : "localhost";
            try {
                Hello obj = (Hello) Naming.lookup("//" + host + "/HelloServer");
                System.out.println("Message reçu de HelloServer : " + obj.sayHello());
            } catch (Exception e) {
                System.err.println("Erreur RMI : " + e.getMessage());
            }
            return;
        }

        HelloClient applet = new HelloClient();
        if (args.length > 0) {
            applet.hote = args[0];
        }

        Frame frame = new Frame("TP4 - Exercice 3 : HelloClient (Applet)");
        frame.add(applet);
        frame.setSize(380, 160);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                applet.stop();
                applet.destroy();
                frame.dispose();
                System.exit(0);
            }
        });

        applet.init();
        applet.start();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
