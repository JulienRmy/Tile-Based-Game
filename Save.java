import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Save {

    public static void saveMap(String filename, int[][] tileMap, int STAGE_HEIGHT, int STAGE_WIDTH) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (int y = 0; y < STAGE_HEIGHT; y++) {
                for (int x = 0; x < STAGE_WIDTH; x++) {
                    // Ecrire la valeur de chaque case, suivie d'un espace ou d'une virgule
                    writer.write(tileMap[y][x] + " ");
                }
                writer.newLine(); // Passer à la ligne suivante après chaque ligne de la matrice
            }
            System.out.println("Game saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadMap(String filename, int[][] tileMap, int STAGE_HEIGHT, int STAGE_WIDTH) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            for (int y = 0; y < STAGE_HEIGHT; y++) {
                String line = reader.readLine(); // Lire une ligne du fichier
                String[] values = line.split(" "); // Diviser la ligne en valeurs
                for (int x = 0; x < STAGE_WIDTH; x++) {
                    tileMap[y][x] = Integer.parseInt(values[x]); // Convertir chaque valeur en entier et l'affecter à
                                                                 // tileMap
                }
            }
            System.out.println("Game loaded successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void deleteSaves() {
        File saveFile = new File("Saves/MapSave.txt");
        if (saveFile.exists()) {
            if (saveFile.delete()) {
                System.out.println("Le fichier save.txt a été supprimé avec succès.");
            } else {
                System.out.println("Échec de la suppression du fichier save.txt.");
            }
        } else {
            System.out.println("Le fichier save.txt n'existe pas.");
        }
    }
}
