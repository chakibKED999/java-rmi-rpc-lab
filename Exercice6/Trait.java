import java.io.Serializable;

/**
 * Exercice 6 - Représente un segment tracé sur le tableau blanc distribué.
 * Implémente Serializable afin d'être transmis par Java RMI.
 */
public class Trait implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int x1;
    private final int y1;
    private final int x2;
    private final int y2;
    private final int couleurRGB;
    private final int epaisseur;

    public Trait(int x1, int y1, int x2, int y2, int couleurRGB, int epaisseur) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.couleurRGB = couleurRGB;
        this.epaisseur = epaisseur;
    }

    public int getX1() { return x1; }
    public int getY1() { return y1; }
    public int getX2() { return x2; }
    public int getY2() { return y2; }
    public int getCouleurRGB() { return couleurRGB; }
    public int getEpaisseur() { return epaisseur; }

    @Override
    public String toString() {
        return "Trait(" + x1 + "," + y1 + " -> " + x2 + "," + y2 + ")";
    }
}
