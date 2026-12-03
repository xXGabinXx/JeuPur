import javax.swing.JPanel;          // La toile sur laquelle on dessine
import java.awt.Graphics;           // Le "pinceau" qui dessine les formes
import java.awt.Color;              // Les couleurs
import java.awt.event.KeyEvent;     // Informations sur une touche (quelle touche, etc.)
import java.awt.event.KeyListener;  // Interface pour réagir au clavier
import java.util.Random;            // Générateur de nombres aléatoires

/* Contient tout le jeu : réglages, boucle de jeu, dessin, clavier */
// extends JPanel : Jeu hérite de JPanel (c'est une toile)
// implements KeyListener : Jeu s'engage à fournir les 3 méthodes du clavier
public class Jeu extends JPanel implements KeyListener {

    // ========== ATTRIBUTS ==========
    // Déclarés dans la classe : ils gardent leur valeur d'une image à l'autre
    // private : seule la classe Jeu peut les modifier
    // final : la valeur ne peut plus changer après la déclaration

    // --- Le carré (joueur) ---
    private int x = 100;            // Position horizontale du carré (coin haut gauche, 0 = bord gauche)
    private int y = 100;            // Position verticale du carré (coin haut gauche, 0 = bord haut)
    private final int taille = 50;  // Côté du carré en pixels
    private final int vitesse = 4;  // Pixels parcourus par image quand une flèche est enfoncée

    // --- Les flèches : true = enfoncée, false = relâchée ---
    // Mis à jour par le clavier, lus par la boucle de jeu
    private boolean gauche = false;
    private boolean droite = false;
    private boolean haut = false;
    private boolean bas = false;

    // --- Le cercle (cible à attraper) ---
    private int cercleX = 40;             // Position horizontale de départ (coin haut gauche du cercle)
    private int cercleY = 120;            // Position verticale de départ
    private final int tailleCercle = 40;  // Diamètre du cercle en pixels

    // --- Le score et le hasard ---
    private int score = 0;                       // Nombre de cercles attrapés
    private final Random hasard = new Random();  // Générateur aléatoire, créé une seule fois

    // --- Le chrono et l'état de la partie ---
    // long : entier plus grand que int, nécessaire pour les millisecondes
    private final long duree = 30 * 1000;  // Durée d'une partie : 30 secondes = 30 000 ms
    private long debut;                    // Instant du début de partie (rempli par nouvellePartie)
    private boolean enCours = true;        // true = partie en cours, false = Game Over

    // ========== CONSTRUCTEUR ==========
    // Même nom que la classe, pas de type de retour
    // Exécuté une seule fois, automatiquement, lors du "new Jeu()"
    public Jeu() {
        setBackground(Color.BLACK); // Couleur de fond de la toile (méthode héritée de JPanel)
        addKeyListener(this);       // Cette toile écoute son propre clavier (this = l'objet Jeu lui-même)
        setFocusable(true);         // Autorise la toile à recevoir le clavier
    }

    // ========== NOUVELLE PARTIE ==========
    // Remet tout dans l'état de départ.
    // Appelée au lancement (demarrer) et après un Game Over (touche Entrée)
    private void nouvellePartie() {
        score = 0;                           // Score remis à zéro
        x = 100;                             // Carré replacé à sa position de départ
        y = 100;
        debut = System.currentTimeMillis();  // Le chrono repart de maintenant (ms depuis 1970)
        enCours = true;                      // La partie reprend
    }

    // ========== BOUCLE DE JEU ==========
    // Lance la boucle dans un fil d'exécution parallèle (thread)
    // pour que la fenêtre reste libre de s'afficher pendant que le jeu tourne
    public void demarrer() {
        nouvellePartie();        // Le chrono démarre ici, au lancement de la boucle
                                 // (pas à la création du Jeu, sinon il tournerait déjà avant l'affichage)

        new Thread(() -> {       // Crée un thread ; la lambda () -> {…} est le code qu'il exécutera
            while (true) {       // Boucle infinie : tourne tant que le programme est ouvert

                // ----- 1. MISE À JOUR : seulement si la partie est en cours -----
                // En Game Over, tout ce bloc est ignoré : le jeu se fige
                if (enCours) {

                    // a) Déplacement selon les flèches enfoncées
                    //    if séparés (pas else if) : deux flèches à la fois → diagonale
                    if (gauche) { x -= vitesse; }  // Vers la gauche : x diminue
                    if (droite) { x += vitesse; }  // Vers la droite : x augmente
                    if (haut)   { y -= vitesse; }  // Vers le haut : y diminue (en Swing, y augmente vers le bas)
                    if (bas)    { y += vitesse; }  // Vers le bas : y augmente

                    // b) Blocage contre les bords : le carré est collé au bord au lieu de sortir
                    if (x < 0) { x = 0; }                                             // Bord gauche
                    if (x + taille > getWidth()) { x = getWidth() - taille; }         // Bord droit
                    if (y < 0) { y = 0; }                                             // Bord haut
                    if (y + taille > getHeight()) { y = getHeight() - taille; }       // Bord bas

                    // c) Collision carré / cercle ("boîte contre boîte")
                    //    Le cercle est traité comme un carré de côté tailleCercle.
                    //    Les deux se touchent s'ils se chevauchent sur les DEUX axes à la fois (&&)
                    if (x < cercleX + tailleCercle      // Gauche du carré avant la droite du cercle
                            && x + taille > cercleX     // Droite du carré après la gauche du cercle
                            && y < cercleY + tailleCercle   // Haut du carré avant le bas du cercle
                            && y + taille > cercleY) {      // Bas du carré après le haut du cercle
                        score++;          // Cercle attrapé : +1 au score (raccourci de score += 1)
                        placerCercle();   // Le cercle réapparaît ailleurs, au hasard
                    }

                    // d) Fin du temps : temps écoulé (maintenant - debut) ≥ durée ?
                    if (System.currentTimeMillis() - debut >= duree) {
                        enCours = false;  // Game Over
                    }
                }

                // ----- 2. DESSIN : toujours, même en Game Over (sinon l'écran de fin ne s'afficherait pas) -----
                repaint();       // Demande à Java de rappeler paintComponent()

                // ----- 3. ATTENTE -----
                try {
                    Thread.sleep(16); // Pause de 16 ms → environ 60 images/seconde
                } catch (InterruptedException e) {   // Erreur possible si le thread est interrompu
                    throw new RuntimeException(e);   // On la relance (arrête le programme)
                }
            }
        }).start();              // Démarre le thread (sans start(), rien ne se passe)
    }

    // ========== PLACER LE CERCLE AU HASARD ==========
    // private : méthode interne, utilisée seulement par la classe Jeu
    // Le cercle doit rester entièrement dans la toile :
    //   cercleX + tailleCercle ≤ getWidth()  →  cercleX va de 0 à getWidth() - tailleCercle
    // nextInt(n) renvoie un entier de 0 à n - 1, d'où le "+ 1" pour inclure la valeur maximale
    private void placerCercle() {
        cercleX = hasard.nextInt(getWidth() - tailleCercle + 1);   // Position horizontale aléatoire
        cercleY = hasard.nextInt(getHeight() - tailleCercle + 1);  // Position verticale aléatoire
    }

    // ========== DESSIN ==========
    // Remplace la méthode de dessin de JPanel
    // Appelée par Java à chaque repaint() : on ne l'appelle jamais soi-même
    @Override // Indique qu'on remplace une méthode existante (vérifié par IntelliJ)
    protected void paintComponent(Graphics g) { // g = le pinceau fourni par Java
        super.paintComponent(g); // Version d'origine : efface l'image précédente et peint le fond

        g.setColor(Color.WHITE);  // Textes en blanc

        if (enCours) {
            // ----- Écran de jeu -----

            // Temps restant en secondes = (durée - temps écoulé) / 1000
            // Division entière : 29 999 ms → 29 s
            long restant = (duree - (System.currentTimeMillis() - debut)) / 1000;

            // "+" colle le texte et les valeurs des nombres (concaténation)
            g.drawString("Score : " + score + "   Temps : " + restant, 0, 20);

            // Cercle (cible) : x, y, largeur, hauteur
            g.setColor(Color.BLUE);
            g.fillOval(cercleX, cercleY, tailleCercle, tailleCercle);

            // Carré (joueur), dessiné en dernier pour passer par-dessus le cercle
            g.setColor(Color.ORANGE);
            g.fillRect(x, y, taille, taille);

        } else {
            // ----- Écran de fin (Game Over) -----
            // Placé vers le centre : getWidth() / 2 et getHeight() / 2
            // On décale x vers la gauche (≈ moitié de la largeur du texte) pour le centrer à l'œil
            // Lignes espacées de 20 pixels pour ne pas se chevaucher
            int milieuX = getWidth() / 2;
            int milieuY = getHeight() / 2;
            g.drawString("GAME OVER !", milieuX - 35, milieuY - 20);
            g.drawString("Score final : " + score, milieuX - 40, milieuY);
            g.drawString("Entrée pour rejouer", milieuX - 55, milieuY + 20);
        }
    }

    // ========== CLAVIER (méthodes imposées par l'interface KeyListener) ==========

    // Appelée quand une touche produit un caractère (lettres, chiffres)
    // Inutile pour un jeu : laissée vide, mais obligatoire à cause de l'interface
    @Override
    public void keyTyped(KeyEvent e) {
    }

    // Appelée quand une touche est ENFONCÉE : on mémorise l'état, on ne déplace rien ici
    // e = l'événement, e.getKeyCode() = code de la touche concernée
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT)  { gauche = true; }  // Flèche gauche enfoncée
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) { droite = true; }  // Flèche droite enfoncée
        if (e.getKeyCode() == KeyEvent.VK_UP)    { haut = true; }    // Flèche haut enfoncée
        if (e.getKeyCode() == KeyEvent.VK_DOWN)  { bas = true; }     // Flèche bas enfoncée

        // Entrée relance une partie, seulement en Game Over
        // !enCours = "pas en cours" (équivalent de enCours == false)
        if (!enCours && e.getKeyCode() == KeyEvent.VK_ENTER) {
            nouvellePartie();
        }
    }

    // Appelée quand une touche est RELÂCHÉE
    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT)  { gauche = false; } // Flèche gauche relâchée
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) { droite = false; } // Flèche droite relâchée
        if (e.getKeyCode() == KeyEvent.VK_UP)    { haut = false; }   // Flèche haut relâchée
        if (e.getKeyCode() == KeyEvent.VK_DOWN)  { bas = false; }    // Flèche bas relâchée
    }
}
