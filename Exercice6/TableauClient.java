import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Exercice 6 - Client du tableau blanc distribué (Java RMI + Swing).
 * Permet à plusieurs utilisateurs de dessiner simultanément sur le même tableau partagé.
 * Inclut un mode --test pour vérifier la réplication RMI en ligne de commande.
 */
public class TableauClient extends UnicastRemoteObject implements TableauClientInterface {

    private final List<Trait> traits = Collections.synchronizedList(new ArrayList<>());
    private final ZoneDessin zoneDessin;
    private final boolean modeTest;

    private Color couleurActive = Color.BLACK;
    private int epaisseurActive = 3;

    public TableauClient(List<Trait> historiqueInitial, boolean modeTest) throws RemoteException {
        super();
        this.modeTest = modeTest;
        if (historiqueInitial != null) {
            traits.addAll(historiqueInitial);
        }
        this.zoneDessin = modeTest ? null : new ZoneDessin();
    }

    @Override
    public void recevoirTrait(Trait trait) throws RemoteException {
        traits.add(trait);
        if (modeTest) {
            System.out.println("Callback reçu : " + trait);
        } else if (zoneDessin != null) {
            SwingUtilities.invokeLater(zoneDessin::repaint);
        }
    }

    @Override
    public void effacerTableau() throws RemoteException {
        traits.clear();
        if (modeTest) {
            System.out.println("Callback reçu : tableau effacé.");
        } else if (zoneDessin != null) {
            SwingUtilities.invokeLater(zoneDessin::repaint);
        }
    }

    /** Panneau de dessin affichant tous les traits synchronisés. */
    private class ZoneDessin extends JPanel {
        ZoneDessin() {
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            synchronized (traits) {
                for (Trait t : traits) {
                    g2.setColor(new Color(t.getCouleurRGB()));
                    g2.setStroke(new BasicStroke(t.getEpaisseur(), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawLine(t.getX1(), t.getY1(), t.getX2(), t.getY2());
                }
            }
        }
    }

    public static void main(String[] args) {
        try {
            if (args.length >= 1 && "--test".equals(args[0])) {
                String hote = (args.length >= 2) ? args[1] : "localhost";
                TableauServerInterface srv = (TableauServerInterface) Naming.lookup("//" + hote + "/TableauBlanc");
                TableauClient clientTest = new TableauClient(null, true);
                List<Trait> hist = srv.enregistrerClient(clientTest);
                System.out.println("Historique initial : " + hist.size() + " trait(s).");
                srv.diffuserTrait(new Trait(10, 10, 100, 100, Color.BLUE.getRGB(), 3));
                srv.effacerTout();
                srv.deconnecterClient(clientTest);
                UnicastRemoteObject.unexportObject(clientTest, true);
                return;
            }

            String nomClient = (args.length >= 1) ? args[0] : "Utilisateur";
            String hote = (args.length >= 2) ? args[1] : "localhost";

            TableauServerInterface serveur = (TableauServerInterface) Naming.lookup("//" + hote + "/TableauBlanc");
            TableauClient client = new TableauClient(null, false);
            List<Trait> historique = serveur.enregistrerClient(client);
            client.traits.addAll(historique);

            final int[] dernierPoint = new int[2];
            client.zoneDessin.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    dernierPoint[0] = e.getX();
                    dernierPoint[1] = e.getY();
                }
            });

            client.zoneDessin.addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseDragged(MouseEvent e) {
                    int x = e.getX();
                    int y = e.getY();
                    Trait trait = new Trait(
                            dernierPoint[0], dernierPoint[1], x, y,
                            client.couleurActive.getRGB(), client.epaisseurActive
                    );
                    dernierPoint[0] = x;
                    dernierPoint[1] = y;
                    try {
                        serveur.diffuserTrait(trait);
                    } catch (RemoteException ex) {
                        System.err.println("Erreur diffusion trait : " + ex.getMessage());
                    }
                }
            });

            JPanel barreOutils = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JButton btnNoir = new JButton("Noir");
            JButton btnRouge = new JButton("Rouge");
            JButton btnBleu = new JButton("Bleu");
            JButton btnVert = new JButton("Vert");
            JButton btnEffacer = new JButton("Effacer tout");

            btnNoir.addActionListener(e -> client.couleurActive = Color.BLACK);
            btnRouge.addActionListener(e -> client.couleurActive = Color.RED);
            btnBleu.addActionListener(e -> client.couleurActive = Color.BLUE);
            btnVert.addActionListener(e -> client.couleurActive = new Color(0, 140, 0));
            btnEffacer.addActionListener(e -> {
                try {
                    serveur.effacerTout();
                } catch (RemoteException ex) {
                    System.err.println("Erreur effacement : " + ex.getMessage());
                }
            });

            barreOutils.add(btnNoir);
            barreOutils.add(btnRouge);
            barreOutils.add(btnBleu);
            barreOutils.add(btnVert);
            barreOutils.add(btnEffacer);

            JFrame fenetre = new JFrame("TP4 - Tableau Blanc Distribué (" + nomClient + ")");
            fenetre.setSize(680, 480);
            fenetre.setLayout(new BorderLayout());
            fenetre.add(barreOutils, BorderLayout.NORTH);
            fenetre.add(client.zoneDessin, BorderLayout.CENTER);

            fenetre.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    try {
                        serveur.deconnecterClient(client);
                        UnicastRemoteObject.unexportObject(client, true);
                    } catch (Exception ignored) {
                    }
                    fenetre.dispose();
                    System.exit(0);
                }
            });

            fenetre.setLocationRelativeTo(null);
            fenetre.setVisible(true);
        } catch (Exception e) {
            System.err.println("Erreur TableauClient : " + e.toString());
        }
    }
}
