package model;
import java.util.Random;

public class Map {

    /**
     * Génère aléatoirement une rivière dans la grille.
     */
    public static void generateRiver(int[][] tileMap, boolean[][] tileIsFree, int STAGE_HEIGHT, int STAGE_WIDTH) {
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
            // car il ne pourra jamais etre inferieur a 0 ou superieur STAGE_WIDTH (Tant que
            // stage_height et stage widht reste inchangée)
            if (currentY == 14) {
                tileMap[currentY][currentX] = 19;
                tileIsFree[currentY][currentX] =false;
                currentY++;    
            } else if (currentY == 17) {
                tileMap[currentY][currentX] = 20;
                tileIsFree[currentY][currentX] =false;
                break;
            }

            else {
                switch (direction) {
                    case 0, 3: // Bas
                        // Placer une tuile de rivière (par exemple, "2" pour rivière droite)
                        tileMap[currentY][currentX] = (currentY > 14) ? 14 : 2;
                        tileIsFree[currentY][currentX] =false;
                        currentY++;
                        break;

                    case 1: // Droite
                        tileMap[currentY][currentX] = (currentY > 13) ? 18 : 6;
                        tileIsFree[currentY][currentX] =false;
                        currentX++;
                        tileMap[currentY][currentX] = (currentY > 13) ? 15 : 3;
                        tileIsFree[currentY][currentX] =false;
                        currentY++;
                        if (currentY == 14 || currentY == 17)
                            break;
                        else {
                            tileMap[currentY][currentX] = (currentY > 14) ? 14 : 2;
                            tileIsFree[currentY][currentX] =false;
                            currentY++;
                        }
                        break;

                    case 2: // Gauche
                        tileMap[currentY][currentX] = (currentY > 13) ? 17 : 5;
                        tileIsFree[currentY][currentX] =false;
                        currentX--;
                        tileMap[currentY][currentX] = (currentY > 13) ? 16 : 4;
                        tileIsFree[currentY][currentX] =false;
                        currentY++;
                        if (currentY == 14 || currentY == 17)
                            break;
                        else {
                            tileMap[currentY][currentX] = (currentY > 14) ? 14 : 2;
                            tileIsFree[currentY][currentX] =false;
                            currentY++;
                        }
                        break;
                }
            }
        }
    }
    
    


    //genere aléatoirement le sol 
    public static void generateFloor(int[][] tileMap, int STAGE_HEIGHT, int STAGE_WIDTH) {
        Random rand = new Random();
        for (int y = 0; y < STAGE_HEIGHT; y++) {
            for (int x = 0; x < STAGE_WIDTH; x++) {
                // 80% de tuiles herbe, 20% de tuiles herbe avec fleurs
                tileMap[y][x] = rand.nextInt(5) == 0 ? 1 : 0;
            }
        }
    }
    
    public static void generateWormhole(int[][] tileMap,int STAGE_HEIGHT, int STAGE_WIDTH){
        Random rand = new Random();
        int count=0;
        int nbrWormHole=3;
        while (count<nbrWormHole){
            int rndX= rand.nextInt(25,35);
            int rndY=rand.nextInt(0,14);
            tileMap[rndY][rndX]= 21;
            count++;
        }

    }

    //genere aléatoirement la mer 
    public static void generateMer(int[][] tileMap, boolean[][] tileIsFree, int STAGE_HEIGHT, int STAGE_WIDTH) {
        Random rand = new Random();
        for (int y = 18; y < STAGE_HEIGHT; y++) {
            for (int x = 0; x < STAGE_WIDTH; x++) {
                // 80% de tuiles herbe, 20% de tuiles herbe avec fleurs
                tileMap[y][x] = rand.nextInt(5) == 0 ? 7 : 8;
                tileIsFree[y][x] =false;
            }
        }

        for (int x = 0; x < STAGE_WIDTH; x++) {
            tileMap[17][x] = 9;
            tileIsFree[17][x] =false;
        }
    }

    //genere aléatoirement la plage 
    public static void generatePlage(int[][] tileMap, int STAGE_HEIGHT, int STAGE_WIDTH) {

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
}
