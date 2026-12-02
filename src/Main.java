import javax.swing.*; // Importe toutes les classes de Swing (fenêtres, panneaux…)

/* Point de départ du programme : crée la fenêtre, y place le jeu et le démarre */
public class Main {

    public static void main(String[] args) {
        System.out.println("Bonjour");

        JFrame fenetre = new JFrame();
        fenetre.setTitle("JEU 1");
        fenetre.setSize(350, 250);
        fenetre.setLocationRelativeTo(null);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Jeu toile = new Jeu(); // Type Jeu pour pouvoir appeler demarrer()
        fenetre.add(toile);

        fenetre.setVisible(true);

        toile.demarrer(); // Lance la boucle de jeu (animation)
    }
}
