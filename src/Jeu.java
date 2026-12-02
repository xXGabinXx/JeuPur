import javax.swing.JPanel; // La toile sur laquelle on dessine
import java.awt.Graphics;  // Le "pinceau" qui dessine les formes
import java.awt.Color;     // Les couleurs

/* Contient tout le jeu : réglages, boucle de jeu, dessin */
public class Jeu extends JPanel { // Jeu hérite de JPanel : c'est une toile + notre code

    // --- ATTRIBUTS (gardent leur valeur d'une image à l'autre) ---
    private int x = 100;            // Position horizontale du carré
    private int y = 100;            // Position verticale du carré
    private final int taille = 50;  // Côté du carré (final = constant)
    private int vitesseX = 2;       // Positif = droite, négatif = gauche
    private int vitesseY = 1;       // Positif = bas, négatif = haut

    // --- CONSTRUCTEUR : exécuté une seule fois, lors du "new Jeu()" ---
    public Jeu() {
        setBackground(Color.BLACK);
    }

    // --- BOUCLE DE JEU : tourne dans un thread parallèle ---
    public void demarrer() {
        new Thread(() -> {
            while (true) {
                // 1. MISE À JOUR
                x += vitesseX;
                y += vitesseY;

                // Rebond horizontal
                if (x + taille >= getWidth()) {
                    vitesseX = -vitesseX;
                }
                else if (x <= 0) {
                    vitesseX = -vitesseX;
                }

                // Rebond vertical (if séparé : le carré peut toucher un coin)
                if (y + taille >= getHeight()) {
                    vitesseY = -vitesseY;
                }
                else if (y <= 0) {
                    vitesseY = -vitesseY;
                }

                // 2. DESSIN
                repaint();

                // 3. ATTENTE : 16 ms → environ 60 images/seconde
                try {
                    Thread.sleep(16);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
    }

    // --- DESSIN : appelé par Java à chaque repaint() ---
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.WHITE);
        g.drawString("Score : 0", 0, 10);

        g.setColor(Color.BLUE);
        g.fillOval(0, 50, 40, 40);

        g.setColor(Color.ORANGE);
        g.drawRect(x, y, taille, taille);
        g.fillRect(x, y, taille, taille);
    }
}
