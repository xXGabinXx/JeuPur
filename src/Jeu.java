import javax.swing.JPanel;          // La toile sur laquelle on dessine
import java.awt.Graphics;           // Le "pinceau" qui dessine les formes
import java.awt.Color;              // Les couleurs
import java.awt.event.KeyEvent;     // Informations sur une touche (quelle touche, etc.)
import java.awt.event.KeyListener;  // Interface pour réagir au clavier

/* Contient tout le jeu : réglages, boucle de jeu, dessin, clavier */
// extends JPanel : Jeu hérite de JPanel (c'est une toile)
// implements KeyListener : Jeu s'engage à fournir les 3 méthodes du clavier
public class Jeu extends JPanel implements KeyListener {

    // --- ATTRIBUTS ---
    // Déclarés dans la classe : ils gardent leur valeur d'une image à l'autre
    // private : seule la classe Jeu peut les modifier
    private int x = 100;            // Position horizontale du carré (coin haut gauche, 0 = bord gauche)
    private int y = 100;            // Position verticale du carré (coin haut gauche, 0 = bord haut)
    private final int taille = 50;  // Côté du carré en pixels ; final = ne peut plus être modifié
    private final int vitesse = 4;  // Pixels parcourus par image quand une flèche est enfoncée

    // État des flèches : true = enfoncée, false = relâchée
    // Mis à jour par le clavier, lus par la boucle de jeu
    private boolean gauche = false;
    private boolean droite = false;
    private boolean haut = false;
    private boolean bas = false;

    // --- CONSTRUCTEUR ---
    // Même nom que la classe, pas de type de retour
    // Exécuté une seule fois, automatiquement, lors du "new Jeu()"
    public Jeu() {
        setBackground(Color.BLACK); // Couleur de fond de la toile (méthode héritée de JPanel)
        addKeyListener(this);       // Cette toile écoute son propre clavier (this = l'objet Jeu lui-même)
        setFocusable(true);         // Autorise la toile à recevoir le clavier
    }

    // --- BOUCLE DE JEU ---
    // Lance la boucle dans un fil d'exécution parallèle (thread)
    // pour que la fenêtre reste libre de s'afficher pendant que le jeu tourne
    public void demarrer() {
        new Thread(() -> {       // Crée un thread ; la lambda () -> {…} est le code qu'il exécutera
            while (true) {       // Boucle infinie : tourne tant que le programme est ouvert

                // 1. MISE À JOUR

                // Déplacement selon les flèches enfoncées
                // if séparés (pas else if) : deux flèches à la fois → diagonale
                if (gauche) {        // Raccourci de "if (gauche == true)"
                    x -= vitesse;    // Vers la gauche : x diminue
                }
                if (droite) {
                    x += vitesse;    // Vers la droite : x augmente
                }
                if (haut) {
                    y -= vitesse;    // Vers le haut : y diminue (en Swing, y augmente vers le bas)
                }
                if (bas) {
                    y += vitesse;    // Vers le bas : y augmente
                }

                // Bords : on bloque le carré contre le bord au lieu de le laisser sortir
                if (x < 0) {                    // Côté gauche (x) dépasse le bord gauche
                    x = 0;                      // → collé au bord gauche
                }
                if (x + taille > getWidth()) {  // Côté droit (x + taille) dépasse le bord droit
                    x = getWidth() - taille;    // → collé au bord droit
                }
                if (y < 0) {                    // Côté haut (y) dépasse le bord haut
                    y = 0;                      // → collé au bord haut
                }
                if (y + taille > getHeight()) { // Côté bas (y + taille) dépasse le bord bas
                    y = getHeight() - taille;   // → collé au bord bas
                }

                // 2. DESSIN
                repaint();       // Demande à Java de rappeler paintComponent()

                // 3. ATTENTE
                try {
                    Thread.sleep(16); // Pause de 16 ms → environ 60 images/seconde
                } catch (InterruptedException e) {   // Erreur possible si le thread est interrompu
                    throw new RuntimeException(e);   // On la relance (arrête le programme)
                }
            }
        }).start();              // Démarre le thread (sans start(), rien ne se passe)
    }

    // --- DESSIN ---
    // Remplace la méthode de dessin de JPanel
    // Appelée par Java à chaque repaint() : on ne l'appelle jamais soi-même
    @Override // Indique qu'on remplace une méthode existante (vérifié par IntelliJ)
    protected void paintComponent(Graphics g) { // g = le pinceau fourni par Java
        super.paintComponent(g); // Version d'origine : efface l'image précédente et peint le fond

        g.setColor(Color.WHITE);          // Couleur active : blanc
        g.drawString("Score : 0", 0, 10); // Texte en (x=0, y=10) — y = bas du texte

        g.setColor(Color.BLUE);           // Couleur active : bleu
        g.fillOval(0, 50, 40, 40);        // Cercle plein : x, y, largeur, hauteur

        g.setColor(Color.ORANGE);         // Couleur active : orange
        g.drawRect(x, y, taille, taille); // Contour du carré, à la position actuelle
        g.fillRect(x, y, taille, taille); // Carré plein, à la position actuelle (suit x et y)
    }

    // --- CLAVIER (méthodes imposées par l'interface KeyListener) ---

    // Appelée quand une touche produit un caractère (lettres, chiffres)
    // Inutile pour un jeu : laissée vide, mais obligatoire à cause de l'interface
    @Override
    public void keyTyped(KeyEvent e) {
    }

    // Appelée quand une touche est ENFONCÉE
    // On ne déplace pas le carré ici : on mémorise juste l'état de la touche
    @Override
    public void keyPressed(KeyEvent e) {     // e = l'événement, contient la touche concernée
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {  // La touche enfoncée est-elle la flèche gauche ?
            gauche = true;                         // → flèche gauche enfoncée
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) { // Flèche droite ?
            droite = true;                         // → flèche droite enfoncée
        }
        if (e.getKeyCode() == KeyEvent.VK_UP) {    // Flèche haut ?
            haut = true;                           // → flèche haut enfoncée
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN) {  // Flèche bas ?
            bas = true;                            // → flèche bas enfoncée
        }
    }

    // Appelée quand une touche est RELÂCHÉE
    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {  // La touche relâchée est-elle la flèche gauche ?
            gauche = false;                        // → flèche gauche relâchée
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) { // Flèche droite ?
            droite = false;                        // → flèche droite relâchée
        }
        if (e.getKeyCode() == KeyEvent.VK_UP) {    // Flèche haut ?
            haut = false;                          // → flèche haut relâchée
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN) {  // Flèche bas ?
            bas = false;                           // → flèche bas relâchée
        }
    }
}
