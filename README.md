# JeuPur

Mini-jeu en **Java pur** : aucune bibliothèque externe, seulement Swing/AWT, fourni avec le JDK.
Projet d'apprentissage de Java, écrit étape par étape : la boucle de jeu, le dessin et le clavier sont codés à la main.

## Lancer le jeu

**Avec IntelliJ IDEA :** ouvrir le projet, puis lancer `src/Main.java` avec ▶.

**En ligne de commande** (JDK 17+) :

```bash
javac -d out src/*.java
java -cp out Main
```

## Commandes

| Touche | Action |
|---|---|
| ← → ↑ ↓ | Déplacer le carré (deux flèches = diagonale) |

| Entrée | Rejouer (après le Game Over) |

**But :** attraper un maximum de cercles bleus en 30 secondes. Chaque cercle attrapé rapporte 1 point et réapparaît ailleurs.

## Structure

| Fichier | Rôle |
|---|---|
| `src/Main.java` | Point d'entrée : crée la fenêtre (`JFrame`), y place le jeu et le démarre |
| `src/Jeu.java` | Le jeu : attributs, boucle de jeu (thread), dessin (`paintComponent`), clavier (`KeyListener`) |

## Notions apprises, étape par étape

Chaque étape correspond à un commit : `git log` pour les voir, `git checkout <commit>` pour revenir à une version.

1. **Point d'entrée** : structure d'une classe Java, méthode `main`, `System.out.println`
2. **Fenêtre** : `import`, création d'objet avec `new`, `JFrame`
3. **Dessin** : héritage (`extends JPanel`), constructeur, `@Override paintComponent`, `Graphics`
4. **Boucle de jeu** : attributs, `Thread` + lambda, `while (true)`, `repaint()`, `Thread.sleep`
5. **Rebond** : collisions avec les bords, `vitesse = -vitesse`
6. **Rebond sur 4 bords** : deux axes indépendants, attribut `final`
7. **Clavier** : interface `KeyListener`, état des touches en `boolean`, focus, blocage contre les bords
8. **Mini-jeu « attrape le cercle »** : collision boîte contre boîte (`&&`), `java.util.Random`, score affiché avec `"Score : " + score`
9. **Chrono et Game Over** : `System.currentTimeMillis()`, type `long`, division entière, état de partie (`enCours`), méthode `nouvellePartie()`
