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
            System.out.println("Map saved successfully.");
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
            System.out.println("Map loaded successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void deleteSaves() {
        File saveFile1 = new File("Saves/MapSave.txt");
        File saveFile2 = new File("Saves/MapSaveInteract.txt");
    
        if (saveFile1.exists()) {
            if (saveFile1.delete()) {
                System.out.println("Le fichier MapSave.txt a été supprimé avec succès.");
            } else {
                System.out.println("Échec de la suppression du fichier MapSave.txt.");
            }
        } else {
            System.out.println("Le fichier MapSave.txt n'existe pas.");
        }
    
        if (saveFile2.exists()) {
            if (saveFile2.delete()) {
                System.out.println("Le fichier MapSaveInteract.txt a été supprimé avec succès.");
            } else {
                System.out.println("Échec de la suppression du fichier MapSaveInteract.txt.");
            }
        } else {
            System.out.println("Le fichier MapSaveInteract.txt n'existe pas.");
        }
    }

    public static void loadMapInteract(String filename, boolean[][] tileIsFree, int STAGE_HEIGHT, int STAGE_WIDTH) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            for (int y = 0; y < STAGE_HEIGHT; y++) {
                String line = reader.readLine(); // Lire une ligne du fichier
                if (line == null) {
                    throw new IOException("Fichier trop court : pas assez de lignes pour remplir la carte.");
                }
                String[] values = line.split(" "); // Diviser la ligne en valeurs
                if (values.length < STAGE_WIDTH) {
                    throw new IOException("Fichier invalide : ligne " + y + " contient moins de valeurs que STAGE_WIDTH.");
                }
                for (int x = 0; x < STAGE_WIDTH; x++) {
                    // Convertir chaque valeur en boolean ("true" -> true, "false" -> false)
                    tileIsFree[y][x] = Boolean.parseBoolean(values[x]);
                }
            }
            System.out.println("MapInteract loaded successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void saveMapInteract(String filename, boolean[][] tileIsFree, int STAGE_HEIGHT, int STAGE_WIDTH) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (int y = 0; y < STAGE_HEIGHT; y++) {
                for (int x = 0; x < STAGE_WIDTH; x++) {
                    // Écrire la valeur de chaque case, suivie d'un espace
                    writer.write(tileIsFree[y][x] + " ");
                }
                writer.newLine(); // Passer à la ligne suivante après chaque ligne de la matrice
            }
            System.out.println("MapInteract saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
