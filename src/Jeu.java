import javax.swing.JPanel; // La toile sur laquelle on dessine
import java.awt.Graphics;  // Le "pinceau" qui dessine les formes
import java.awt.Color;     // Les couleurs

/* Contient tout le jeu : réglages et dessin */
public class Jeu extends JPanel { // Jeu hérite de JPanel : c'est une toile + notre code

    // Constructeur : exécuté une seule fois, lors du "new Jeu()"
    public Jeu() {
        setBackground(Color.BLACK); // Couleur de fond de la toile
    }

    // Appelée par Java à chaque fois que la toile doit être affichée
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Efface et peint le fond

        g.setColor(Color.WHITE);
        g.drawString("Score : 0", 0, 10); // Texte (y = bas du texte)

        g.setColor(Color.BLUE);
        g.fillOval(0, 50, 40, 40);        // Cercle plein

        g.setColor(Color.ORANGE);
        g.drawRect(100, 100, 50, 50);     // Contour de carré
        g.fillRect(25, 100, 50, 50);      // Carré plein
    }
}
