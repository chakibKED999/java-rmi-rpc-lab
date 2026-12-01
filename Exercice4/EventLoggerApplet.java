import java.applet.Applet;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.rmi.Naming;

/**
 * Exercice 4 - Applet client EventLoggerApplet comportant deux parties :
 *   1) Saisie et enregistrement d'un événement distant via makeNote(note)
 *   2) Consultation de la liste des journaux du serveur via getList()
 * Inclut un main() ouvrant l'applet dans une fenêtre Frame (Java 21) et un mode CLI (--add / --list).
 */
@SuppressWarnings({"deprecation", "removal"})
public class EventLoggerApplet extends Applet {

    private eEventLogger logger;
    private String hote = "localhost";

    private TextField champNote;
    private TextArea zoneListe;
    private Label statut;

    @Override
    public void init() {
        setLayout(new BorderLayout(8, 8));

        // Partie 1 : création de journaux (makeNote)
        Panel panneauSaisie = new Panel(new BorderLayout(6, 6));
        champNote = new TextField();
        Button btnAjouter = new Button("Ajouter (makeNote)");
        panneauSaisie.add(new Label("Événement :"), BorderLayout.WEST);
        panneauSaisie.add(champNote, BorderLayout.CENTER);
        panneauSaisie.add(btnAjouter, BorderLayout.EAST);

        // Partie 2 : récupération de la liste (getList)
        zoneListe = new TextArea("", 12, 45, TextArea.SCROLLBARS_VERTICAL_ONLY);
        zoneListe.setEditable(false);

        Panel panneauBas = new Panel(new BorderLayout(6, 6));
        Button btnLister = new Button("Actualiser la liste (getList)");
        statut = new Label("Connexion au serveur EventLogger...");
        panneauBas.add(btnLister, BorderLayout.WEST);
        panneauBas.add(statut, BorderLayout.CENTER);

        add(panneauSaisie, BorderLayout.NORTH);
        add(zoneListe, BorderLayout.CENTER);
        add(panneauBas, BorderLayout.SOUTH);

        try {
            logger = (eEventLogger) Naming.lookup("//" + hote + "/EventLogger");
            statut.setText("Connecté à //localhost/EventLogger");
            rafraichirListe();
        } catch (Exception e) {
            statut.setText("Erreur RMI : " + e.getMessage());
        }

        btnAjouter.addActionListener(e -> ajouterNote());
        champNote.addActionListener(e -> ajouterNote());
        btnLister.addActionListener(e -> rafraichirListe());
    }

    private void ajouterNote() {
        if (logger == null) return;
        String texte = champNote.getText().trim();
        if (texte.isEmpty()) return;
        try {
            logger.makeNote(texte);
            champNote.setText("");
            statut.setText("Événement enregistré.");
            rafraichirListe();
        } catch (Exception e) {
            statut.setText("Erreur makeNote : " + e.getMessage());
        }
    }

    private void rafraichirListe() {
        if (logger == null) return;
        try {
            zoneListe.setText(logger.getList());
            statut.setText("Liste mise à jour.");
        } catch (Exception e) {
            statut.setText("Erreur getList : " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Mode CLI optionnel pour tests rapides en terminal
        if (args.length > 0 && ("--add".equals(args[0]) || "--list".equals(args[0]))) {
            try {
                eEventLogger srv = (eEventLogger) Naming.lookup("//localhost/EventLogger");
                if ("--add".equals(args[0]) && args.length >= 2) {
                    srv.makeNote(args[1]);
                    System.out.println("Note ajoutée : " + args[1]);
                } else if ("--list".equals(args[0])) {
                    System.out.println("=== Liste des événements ===");
                    System.out.print(srv.getList());
                }
            } catch (Exception e) {
                System.err.println("Erreur RMI : " + e.getMessage());
            }
            return;
        }

        EventLoggerApplet applet = new EventLoggerApplet();
        if (args.length > 0) {
            applet.hote = args[0];
        }

        Frame frame = new Frame("TP4 - Exercice 4 : Enregistreur d'événements distribué");
        frame.add(applet);
        frame.setSize(520, 320);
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
