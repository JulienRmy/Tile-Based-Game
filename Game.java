import javax.swing.*;

import java.awt.*;
import java.awt.event.KeyAdapter;
// import java.awt.event.MouseAdapter;
// import java.awt.event.MouseEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.util.Random;

public class Game extends JPanel {
    // Dimensions de la grille en nombre de tuiles
    private static final int STAGE_WIDTH = 36;
    private static final int STAGE_HEIGHT = 20;

    // Grille pour stocker les types de tuiles
    private int[][] tileMap;

    private Movement movement;

    // Images des tuiles
    private Image grassTile = new ImageIcon("Imports/tiles/Grass.png").getImage();
    private Image flowerTile = new ImageIcon("Imports/tiles/Flower.png").getImage();
    private Image riverStraight = new ImageIcon("Imports/tiles/RiverStraight.png").getImage();
    private Image riverLeftToDown = new ImageIcon("Imports/tiles/riverLeftToDown.png").getImage();;
    private Image riverRightToDown = new ImageIcon("Imports/tiles/riverRightToDown.png").getImage();;
    private Image riverUpToLeft = new ImageIcon("Imports/tiles/riverUpToLeft.png").getImage();
    private Image riverUpToRight = new ImageIcon("Imports/tiles/riverUpToRight.png").getImage();
    private Image VoidTile = new ImageIcon("Imports/tiles/Void.png").getImage();
    private Image MerAgite = new ImageIcon("Imports/tiles/MerAgite.png").getImage();
    private Image MerCalme = new ImageIcon("Imports/tiles/MerCalme.png").getImage();
    private Image PlageMer = new ImageIcon("Imports/tiles/PlageMer.png").getImage();
    private Image plage = new ImageIcon("Imports/tiles/plage.png").getImage();
    private Image plageCoquillage = new ImageIcon("Imports/tiles/plageCoquillage.png").getImage();
    private Image terrePlage = new ImageIcon("Imports/tiles/terrePlage.png").getImage();
    private Image PlageTerreCoquillage = new ImageIcon("Imports/tiles/PlageTerreCoquillage.png").getImage();
    private Image RiverStraightPlage = new ImageIcon("Imports/tiles/RiverStraightPlage.png").getImage();
    private Image riverPlageLeftToDown = new ImageIcon("Imports/tiles/riverPlageLeftToDown.png").getImage();
    private Image riverPlageRightToDown = new ImageIcon("Imports/tiles/riverPlageRightToDown.png").getImage();
    private Image riverPlageUpToLeft = new ImageIcon("Imports/tiles/riverPlageUpToLeft.png").getImage();
    private Image riverPlageUpToRight = new ImageIcon("Imports/tiles/riverPlageUpToRight.png").getImage();
    private Image RiverStraightPlageTerre = new ImageIcon("Imports/tiles/RiverStraightPlageTerre.png").getImage();
    private Image RiverEnd = new ImageIcon("Imports/tiles/RiverEnd.png").getImage();

    private boolean isInventoryVisible = false;

    public Game() {
        
        // Initialiser la grille 
        tileMap = new int[STAGE_HEIGHT][STAGE_WIDTH];

        // Vérifier si une save existe et la charge si c'est le cas genere la map sinon
        File saveFile = new File("Saves/MapSave.txt");
        if (!saveFile.exists()) {
            generateFloor();
            generatePlage();
            generateMer();
            generateRiver();
        }else{
            Save.loadMap("Saves/MapSave.txt", tileMap ,STAGE_HEIGHT , STAGE_WIDTH);
        }
        movement = new Movement(this); //mouvements personnage

        //Affiche l'inventaire
        setFocusable(true);
        requestFocusInWindow();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_E) {
                    // Basculer l'état de l'inventaire
                    isInventoryVisible = !isInventoryVisible;
                    repaint(); // Redessiner le panneau
                }
            }
        });

    }

    //genere aléatoirement le sol 
    private void generateFloor() {
        Random rand = new Random();
        for (int y = 0; y < STAGE_HEIGHT; y++) {
            for (int x = 0; x < STAGE_WIDTH; x++) {
                // 80% de tuiles herbe, 20% de tuiles herbe avec fleurs
                tileMap[y][x] = rand.nextInt(5) == 0 ? 1 : 0;
            }
        }
    }

    //genere aléatoirement la mer 
    private void generateMer() {
        Random rand = new Random();
        for (int y = 18; y < STAGE_HEIGHT; y++) {
            for (int x = 0; x < STAGE_WIDTH; x++) {
                // 80% de tuiles herbe, 20% de tuiles herbe avec fleurs
                tileMap[y][x] = rand.nextInt(5) == 0 ? 7 : 8;
            }
        }

        for (int x = 0; x < STAGE_WIDTH; x++) {
            tileMap[17][x] = 9;
        }
    }

    //genere aléatoirement la plage 
    private void generatePlage() {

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
     * Génère aléatoirement une rivière dans la grille.
     */
    private void generateRiver() {
        Random rand = new Random();

        // Choisir un point de départ aléatoire sur un bord
        int startX = rand.nextInt(STAGE_WIDTH / 5) + STAGE_WIDTH * 2 / 5;// Commence en haut au millieu
        int startY = 0;

        // Initialiser les coordonnées actuelles
        int currentX = startX;
        int currentY = startY;

        while (currentY < STAGE_HEIGHT - 1) {
            // Déterminer aleatoirement la direction suivante (gauche, bas, droite)
            int direction = rand.nextInt(4);

            // pour les tuilles de changement de texture (de la terre au sables / du sable a
            // la mer) il est plus simple de les determiniser que de devoir refaire 8
            // nouvelles textures avec des test de partout

            // dans tout le code il ne serra pas necesaire de faire des test sur currentX
            // car il ne pourra jamais etre inferieur a 0 ou superieur STAGE_WIDHT (Tant que
            // stage_height et stage widht reste inchangée)
            if (currentY == 14) {
                tileMap[currentY][currentX] = 19;
                currentY++;
            } else if (currentY == 17) {
                tileMap[currentY][currentX] = 20;
                break;
            }

            else {
                switch (direction) {
                    case 0, 3: // Bas
                        // Placer une tuile de rivière (par exemple, "2" pour rivière droite)
                        tileMap[currentY][currentX] = (currentY > 14) ? 14 : 2;
                        currentY++;
                        break;

                    case 1: // Droite
                        tileMap[currentY][currentX] = (currentY > 13) ? 18 : 6;
                        currentX++;
                        tileMap[currentY][currentX] = (currentY > 13) ? 15 : 3;
                        currentY++;
                        if (currentY == 14 || currentY == 17)
                            break;
                        else {
                            tileMap[currentY][currentX] = (currentY > 14) ? 14 : 2;
                            currentY++;
                        }
                        break;

                    case 2: // Gauche
                        tileMap[currentY][currentX] = (currentY > 13) ? 17 : 5;
                        currentX--;
                        tileMap[currentY][currentX] = (currentY > 13) ? 16 : 4;
                        currentY++;
                        if (currentY == 14 || currentY == 17)
                            break;
                        else {
                            tileMap[currentY][currentX] = (currentY > 14) ? 14 : 2;
                            currentY++;
                        }
                        break;
                }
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
                    case 0: tileImage = grassTile; break;
                    case 1: tileImage = flowerTile; break;
                    case 2: tileImage = riverStraight; break;
                    case 3: tileImage = riverLeftToDown; break;
                    case 4: tileImage = riverRightToDown; break;
                    case 5: tileImage = riverUpToLeft; break;
                    case 6: tileImage = riverUpToRight; break;
                    case 7: tileImage = MerAgite; break;
                    case 8: tileImage = MerCalme; break;
                    case 9: tileImage = PlageMer; break;
                    case 10: tileImage = plage; break;
                    case 11: tileImage = plageCoquillage; break;
                    case 12: tileImage = terrePlage; break;
                    case 13: tileImage = PlageTerreCoquillage; break;
                    case 14: tileImage = RiverStraightPlage; break;
                    case 15: tileImage = riverPlageLeftToDown; break;
                    case 16: tileImage = riverPlageRightToDown; break;
                    case 17: tileImage = riverPlageUpToLeft; break;
                    case 18: tileImage = riverPlageUpToRight; break;
                    case 19: tileImage = RiverStraightPlageTerre; break;
                    case 20: tileImage = RiverEnd; break;
                    default: tileImage = VoidTile; 
                }

                // Dessiner le contour noir
                g.setColor(Color.BLACK);
                g.fillRect(x * tileWidth, y * tileHeight, tileWidth, tileHeight);

                // Dessiner l'image de la tuile par-dessus
                g.drawImage(tileImage, x * tileWidth, y * tileHeight, tileWidth, tileHeight, this);
                setFocusable(true);
            }
        }

        int playerX = movement.getPlayerX();   //dessin du personnage aux coordonées (cases) PlayerX;PlayerY
        int playerY = movement.getPlayerY();
        Image crab = new ImageIcon("Imports/Entity/crab.png").getImage();
        g.drawImage(crab, playerX * tileWidth, playerY * tileHeight, tileWidth, tileHeight, this);

        if (isInventoryVisible) {
            Inventory.generateInventory(g, getWidth(), getHeight()); // Affichage de l'inventaire
        }

        Save.saveMap("Saves/MapSave.txt", tileMap ,STAGE_HEIGHT , STAGE_WIDTH);
    
    }

    public void GameStart() {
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