import javax.swing.*; // Importe toutes les classes de Swing (fenêtres, panneaux…)

/* Point de départ du programme : crée la fenêtre et y place le jeu */
public class Main {

    public static void main(String[] args) {
        System.out.println("Bonjour");

        JFrame fenetre = new JFrame();
        fenetre.setTitle("JEU 1");
        fenetre.setSize(350, 250);
        fenetre.setLocationRelativeTo(null);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        fenetre.add(new Jeu()); // Crée la toile du jeu et la pose dans la fenêtre

        fenetre.setVisible(true);
    }
}
