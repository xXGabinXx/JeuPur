import javax.swing.JFrame; // La fenêtre (le cadre)

/* Point de départ du programme : crée la fenêtre */
public class Main {

    public static void main(String[] args) {
        System.out.println("Bonjour");

        JFrame fenetre = new JFrame();       // Crée un objet fenêtre
        fenetre.setTitle("JEU 1");           // Texte de la barre du haut
        fenetre.setSize(350, 250);           // Largeur, hauteur en pixels
        fenetre.setLocationRelativeTo(null); // Centre la fenêtre sur l'écran
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // ✕ = quitter le programme
        fenetre.setVisible(true);            // Affiche la fenêtre (toujours en dernier)
    }
}
