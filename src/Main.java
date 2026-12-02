import javax.swing.*; // Importe toutes les classes de Swing (fenêtres, panneaux…)

/* Point de départ du programme : crée la fenêtre, y place le jeu et le démarre */
public class Main { // Classe principale, son nom = nom du fichier Main.java

    // Méthode appelée par Java au lancement du programme
    // public : appelable de l'extérieur | static : sans créer d'objet Main
    // void : ne renvoie rien | String[] args : arguments de lancement (inutilisés)
    public static void main(String[] args) {
        System.out.println("Bonjour"); // Affiche un texte dans la console

        // --- Création de la fenêtre (le cadre) ---
        JFrame fenetre = new JFrame();       // Crée un objet fenêtre
        fenetre.setTitle("JEU 1");           // Texte de la barre du haut
        fenetre.setSize(350, 250);           // Largeur, hauteur en pixels
        fenetre.setLocationRelativeTo(null); // Centre la fenêtre sur l'écran
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // ✕ = quitter le programme

        // --- Création du jeu (la toile) ---
        Jeu toile = new Jeu(); // Crée la toile ; type Jeu pour pouvoir appeler demarrer()
        fenetre.add(toile);    // Pose la toile dans la fenêtre

        fenetre.setVisible(true); // Affiche la fenêtre (après avoir tout ajouté)

        toile.requestFocusInWindow(); // Donne le focus (le clavier) à la toile, sinon les touches n'y arrivent pas

        toile.demarrer(); // Lance la boucle de jeu
    }
}
