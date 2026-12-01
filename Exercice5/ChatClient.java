import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercice 5 - Client de chat RMI avec fenêtre graphique Swing (et mode --cli optionnel).
 * Reçoit les messages distants par callback RMI et les affiche avec le nom de l'expéditeur.
 */
public class ChatClient extends UnicastRemoteObject implements ChatClientInterface {

    private final String nom;
    private final JTextArea zoneMessages;
    private final boolean modeCli;

    public ChatClient(String nom, JTextArea zoneMessages, boolean modeCli) throws RemoteException {
        super();
        this.nom = nom;
        this.zoneMessages = zoneMessages;
        this.modeCli = modeCli;
    }

    @Override
    public void recevoirMessage(String message) throws RemoteException {
        if (modeCli || zoneMessages == null) {
            System.out.println(message);
        } else {
            SwingUtilities.invokeLater(() -> {
                zoneMessages.append(message + "\n");
                zoneMessages.setCaretPosition(zoneMessages.getDocument().getLength());
            });
        }
    }

    @Override
    public String getNom() throws RemoteException {
        return nom;
    }

    public static void main(String[] args) {
        try {
            // Mode CLI : java ChatClient --cli <Nom> [Hote]
            if (args.length >= 1 && "--cli".equals(args[0])) {
                String nom = (args.length >= 2) ? args[1] : "Utilisateur";
                String hote = (args.length >= 3) ? args[2] : "localhost";

                ChatServerInterface serveur = (ChatServerInterface) Naming.lookup("//" + hote + "/ChatServer");
                ChatClient client = new ChatClient(nom, null, true);
                serveur.enregistrerClient(client);
                System.out.println("Connecté en tant que " + nom + ". Tapez 'end' pour quitter.");

                try (BufferedReader clavier = new BufferedReader(new InputStreamReader(System.in))) {
                    String ligne;
                    while ((ligne = clavier.readLine()) != null) {
                        if ("end".equalsIgnoreCase(ligne.trim())) {
                            break;
                        }
                        if (!ligne.trim().isEmpty()) {
                            serveur.diffuserMessage(nom, ligne);
                        }
                    }
                }
                serveur.deconnecterClient(client);
                UnicastRemoteObject.unexportObject(client, true);
                return;
            }

            // Mode graphique Swing
            String nom = (args.length >= 1)
                    ? args[0]
                    : JOptionPane.showInputDialog(null, "Entrez votre nom :", "Chat RMI", JOptionPane.QUESTION_MESSAGE);
            if (nom == null || nom.trim().isEmpty()) {
                nom = "Anonyme";
            }
            String hote = (args.length >= 2) ? args[1] : "localhost";

            ChatServerInterface serveur = (ChatServerInterface) Naming.lookup("//" + hote + "/ChatServer");

            JTextArea zoneMessages = new JTextArea();
            zoneMessages.setEditable(false);
            zoneMessages.setLineWrap(true);

            JTextField champSaisie = new JTextField();
            JButton btnEnvoyer = new JButton("Envoyer");

            ChatClient client = new ChatClient(nom.trim(), zoneMessages, false);
            serveur.enregistrerClient(client);

            JFrame fenetre = new JFrame("TP4 - Chat RMI : " + client.getNom());
            fenetre.setSize(480, 380);
            fenetre.setLayout(new BorderLayout(6, 6));
            fenetre.add(new JScrollPane(zoneMessages), BorderLayout.CENTER);

            JPanel panneauBas = new JPanel(new BorderLayout(6, 6));
            panneauBas.add(champSaisie, BorderLayout.CENTER);
            panneauBas.add(btnEnvoyer, BorderLayout.EAST);
            fenetre.add(panneauBas, BorderLayout.SOUTH);

            Runnable envoyer = () -> {
                String msg = champSaisie.getText().trim();
                if (!msg.isEmpty()) {
                    try {
                        serveur.diffuserMessage(client.getNom(), msg);
                        champSaisie.setText("");
                    } catch (RemoteException ex) {
                        zoneMessages.append("Erreur d'envoi : " + ex.getMessage() + "\n");
                    }
                }
            };

            btnEnvoyer.addActionListener(e -> envoyer.run());
            champSaisie.addActionListener(e -> envoyer.run());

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
            champSaisie.requestFocusInWindow();
        } catch (Exception e) {
            System.err.println("Erreur ChatClient : " + e.toString());
        }
    }
}
