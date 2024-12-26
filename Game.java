import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class Game extends JPanel {
    // Dimensions de la grille en nombre de tuiles
    private static final int STAGE_WIDTH = 36;
    private static final int STAGE_HEIGHT = 20;

    // Grille pour stocker les types de tuiles
    private int[][] tileMap;
    // Images des tuiles
    private Image grassTile;
    private Image flowerTile;
    private Image riverStraight;
    private Image riverLeftToDown;
    private Image riverRightToDown;
    private Image riverUpToLeft;
    private Image riverUpToRight;
    private Image VoidTile;
    private Image MerAgite;
    private Image MerCalme;
    private Image PlageMer;
    private Image plage;
    private Image plageCoquillage;
    private Image terrePlage;
    private Image PlageTerreCoquillage;
    private Image RiverStraightPlage;

    public Game() {
        // Charger les images des tuiles
        grassTile = new ImageIcon("Imports/tiles/Grass.png").getImage();
        VoidTile = new ImageIcon("Imports/tiles/Void.png").getImage();
        flowerTile = new ImageIcon("Imports/tiles/Flower.png").getImage();

        riverStraight = new ImageIcon("Imports/tiles/RiverStraight.png").getImage();
        riverLeftToDown = new ImageIcon("Imports/tiles/riverLeftToDown.png").getImage();
        riverRightToDown = new ImageIcon("Imports/tiles/riverRightToDown.png").getImage();
        riverUpToLeft = new ImageIcon("Imports/tiles/riverUpToLeft.png").getImage();
        riverUpToRight = new ImageIcon("Imports/tiles/riverUpToRight.png").getImage();

        MerAgite = new ImageIcon("Imports/tiles/MerAgite.png").getImage();
        MerCalme = new ImageIcon("Imports/tiles/MerCalme.png").getImage();

        PlageMer = new ImageIcon("Imports/tiles/PlageMer.png").getImage();

        plage = new ImageIcon("Imports/tiles/plage.png").getImage();
        plageCoquillage = new ImageIcon("Imports/tiles/plageCoquillage.png").getImage();

        terrePlage = new ImageIcon("Imports/tiles/terrePlage.png").getImage();
        PlageTerreCoquillage = new ImageIcon("Imports/tiles/PlageTerreCoquillage.png").getImage();

        RiverStraightPlage = new ImageIcon("Imports/tiles/RiverStraightPlage.png").getImage();

        generateFloor();
        generatePlage();
        generateRiver();
        generateMer();
    }

    private void generateFloor() {
        // Initialiser la grille avec des tuiles aléatoires
        tileMap = new int[STAGE_HEIGHT][STAGE_WIDTH];
        Random rand = new Random();
        for (int y = 0; y < STAGE_HEIGHT; y++) {
            for (int x = 0; x < STAGE_WIDTH; x++) {
                // 80% de tuiles herbe, 20% de tuiles herbe avec fleurs
                tileMap[y][x] = rand.nextInt(5) == 0 ? 1 : 0;
            }
        }
    }

    private void generateMer() {
        Random rand = new Random();
        for (int y = 18; y < STAGE_HEIGHT; y++) {
            for (int x = 0; x < STAGE_WIDTH; x++) {
                // 80% de tuiles herbe, 20% de tuiles herbe avec fleurs
                tileMap[y][x] = rand.nextInt(5) == 0 ? 7 : 8;
            }
        }
    }

    private void generatePlage() {

        for (int x = 0; x < STAGE_WIDTH; x++) {
            tileMap[17][x] = 9;
        }

        for (int x = 0; x < STAGE_WIDTH; x++) {
            tileMap[17][x] = 9;
        }

        Random rand = new Random();
        for (int y = 15; y < 17; y++) {
            for (int x = 0; x < STAGE_WIDTH; x++) {
                tileMap[y][x] = rand.nextInt(10) == 0 ? 11 : 10;
            }
        }

        for (int x = 0; x < STAGE_WIDTH; x++) {
            tileMap[14][x] = rand.nextInt(10) == 0 ? 13 : 12;
        }

    }

    /**
     * Génère une rivière dans la grille.
     */
    private void generateRiver() {
        Random rand = new Random();

        // Choisir un point de départ aléatoire sur un bord
        int startX = rand.nextInt(STAGE_WIDTH / 3) + STAGE_WIDTH / 3;// Commence en haut au millieu
        int startY = 0;

        // Initialiser les coordonnées actuelles
        int currentX = startX;
        int currentY = startY;

        // Longueur maximale de la rivière
        int riverLength = 50;

        while (currentY < STAGE_HEIGHT) {
            // Déterminer aleatoirement la direction suivante (gauche, bas, droite)
            int direction = rand.nextInt(5);

            switch (direction) {
                case 0, 1, 2: // Bas
                    // Placer une tuile de rivière (par exemple, "2" pour rivière)
                    tileMap[currentY][currentX] = (currentY>13) ? 14 : 2;
                    currentY++;
                    break;
                case 3: // Droite
                    tileMap[currentY][currentX] = 6;
                    if (currentX < STAGE_WIDTH - 1)
                        currentX++;

                    tileMap[currentY][currentX] = 3;

                    currentY++;
                    break;
                case 4: // Gauche
                    tileMap[currentY][currentX] = 5;
                    if (currentX >= 0)
                        currentX--;

                    tileMap[currentY][currentX] = 4;

                    currentY++;
                    break;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Calculer la taille dynamique des tuiles
        int tileWidth = getWidth() / STAGE_WIDTH;
        int tileHeight = getHeight() / STAGE_HEIGHT;

        // Dessiner chaque tuile
        for (int y = 0; y < STAGE_HEIGHT; y++) {
            for (int x = 0; x < STAGE_WIDTH; x++) {
                int tileType = tileMap[y][x];
                Image tileImage;

                // Sélectionner l'image en fonction du type de tuile
                switch (tileType) {
                    case 0:
                        tileImage = grassTile; // Herbe
                        break;
                    case 1:
                        tileImage = flowerTile; // Herbe avec fleurs
                        break;
                    case 2:
                        tileImage = riverStraight; // Rivière
                        break;
                    case 3:
                        tileImage = riverLeftToDown; // Rivière de gauche vers le bas
                        break;
                    case 4:
                        tileImage = riverRightToDown; // Rivière de droite vers le bas
                        break;
                    case 5:
                        tileImage = riverUpToLeft; // Rivière du haut vers le bas
                        break;
                    case 6:
                        tileImage = riverUpToRight; // Rivière duhaut vers la droite
                        break;
                    case 7:
                        tileImage = MerAgite; // Rivière du haut vers le bas
                        break;
                    case 8:
                        tileImage = MerCalme; // Rivière duhaut vers la droite
                        break;
                    case 9:
                        tileImage = PlageMer; // Rivière duhaut vers la droite
                        break;
                    case 10:
                        tileImage = plage; // Rivière duhaut vers la droite
                        break;
                    case 11:
                        tileImage = plageCoquillage; // Rivière duhaut vers la droite
                        break;
                    case 12:
                        tileImage = terrePlage; // Rivière duhaut vers la droite
                        break;
                    case 13:
                        tileImage = PlageTerreCoquillage; // Rivière duhaut vers la droite
                        break;
                        case 14:
                        tileImage = RiverStraightPlage; // Rivière duhaut vers la droite
                        break;
                    default:
                        tileImage = VoidTile; // Par défaut
                }

                // Dessiner le contour noir
                g.setColor(Color.BLACK);
                g.fillRect(x * tileWidth, y * tileHeight, tileWidth, tileHeight);

                // Dessiner l'image de la tuile par-dessus
                g.drawImage(tileImage, x * tileWidth, y * tileHeight, tileWidth, tileHeight, this);
            }
        }
    }

    public static void main(String[] args) {
        // Créer la fenêtre
        JFrame frame = new JFrame("Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximiser la fenêtre pour occuper tout l'écran
        // frame.setUndecorated(true); // supprimer la barre de titre

        // Ajouter le panneau de jeu
        Game gamePanel = new Game();
        frame.add(gamePanel);
        frame.setVisible(true);
    }
}