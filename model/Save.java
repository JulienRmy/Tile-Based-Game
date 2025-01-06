package model;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.ImageIcon;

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
                    tileMap[y][x] = Integer.parseInt(values[x]); // Convertir chaque valeur en entier et l'affecter à tileMap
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
        File saveFile3 = new File("Saves/InventorySave.txt");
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

        if (saveFile3.exists()) {
            if (saveFile3.delete()) {
                System.out.println("Le fichier InventorySave.txt a été supprimé avec succès.");
            } else {
                System.out.println("Échec de la suppression du fichier InventorySave.txt.");
            }
        } else {
            System.out.println("Le fichier InventorySave.txt n'existe pas.");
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

    public static void saveInventory(Player player, String filePath) {
        try (FileWriter file = new FileWriter(filePath)) {
            // Parcours de l'inventaire et sauvegarde ligne par ligne
            for (Item item : player.getInventory()) {
                String itemData = item.getName() + "," +
                                  item.getPrice() + "," +
                                  item.getType() + "," +
                                  item.getRarity() + "," +
                                  item.getNumber() + "," +
                                  item.getImagePath();
                file.write(itemData + System.lineSeparator());  // Ajouter chaque objet dans une nouvelle ligne
            }
            System.out.println("Inventory saved to " + filePath);
        } catch (IOException e) {
            System.err.println("Error saving inventory: " + e.getMessage());
        }
    }
    public static void loadInventory(Player player, String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            player.setInventory(new ArrayList<>());  // Réinitialiser l'inventaire

            // Lire chaque ligne et créer un objet Item
            while ((line = reader.readLine()) != null) {
                String[] itemData = line.split(",");
                if (itemData.length == 6) {
                    String name = itemData[0];
                    int price = Integer.parseInt(itemData[1]);
                    String type = itemData[2];
                    int rarity = Integer.parseInt(itemData[3]);
                    int number = Integer.parseInt(itemData[4]);
                    String imagePath = itemData[5];

                    // Créer l'objet Item et l'ajouter à l'inventaire du joueur
                    Item item = new Item(name, price, type, rarity, number, new ImageIcon(imagePath).getImage());
                    player.addItemToInventory(item);
                }
            }
            System.out.println("Inventory loaded from " + filePath);
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }
    }
}

