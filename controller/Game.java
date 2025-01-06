package controller;

import javax.swing.*;

import model.*;
import view.GameView;
import view.InventoryDisplay;
import view.MerchDisplay;

import java.awt.DisplayMode;
import java.awt.Point;
import java.io.File;
import java.util.Arrays;

public class Game {

    private static final int STAGE_WIDTH = 36;
    private static final int STAGE_HEIGHT = 20;

    private int[][] tileMap;
    public static boolean[][] tileIsFree;
    private Select select;

    private Player player;
    private GameView gameView;
    private Sea sea;
    private Wormhole wormhole;
    private Merch merch;
    private MerchDisplay merchDisplay;
    private InventoryDisplay inventoryDisplay;
    private Movement movement;
    private PlayerInput playerInput;
    private Use use;

    public Game() {
        // Initialisation de la carte et des autres éléments
        tileMap = new int[STAGE_HEIGHT][STAGE_WIDTH];
        tileIsFree = new boolean[STAGE_HEIGHT][STAGE_WIDTH];
        for (int i = 0; i < tileIsFree.length; i++) {
            Arrays.fill(tileIsFree[i], true);
        }

        player = new Player(3, 3);
        Item pont = new Item("pont", 50, null, 0, 1, new ImageIcon("Imports/item/pont.png").getImage());
        Item poisson = new Item("bar_commun", 4, null, 3, 3,new ImageIcon("Imports/item/bar_commun.png").getImage());
        Item wormCollector = new Item("pomme", 30, null, 0, 2,new ImageIcon("Imports/item/pomme.png").getImage());
        Item couteau = new Item("couteau", 10, null, 0, 1,new ImageIcon("Imports/item/couteau.png").getImage());
        Item caviar = new Item("caviar", 100, null, 0, 1,new ImageIcon("Imports/item/caviar.png").getImage());
        Item esturgeon = new Item("esturgeon", 100, null, 0, 2,new ImageIcon("Imports/item/esturgeon.png").getImage());

        // Vérification de l'existence d'une sauvegarde
        File saveFile = new File("Saves/MapSave.txt");
        if (!saveFile.exists()) {
            Map.generateFloor(tileMap, STAGE_HEIGHT, STAGE_WIDTH);
            Map.generatePlage(tileMap, STAGE_HEIGHT, STAGE_WIDTH);
            Map.generateMer(tileMap, tileIsFree, STAGE_HEIGHT, STAGE_WIDTH);
            Map.generateRiver(tileMap, tileIsFree, STAGE_HEIGHT, STAGE_WIDTH);
            Map.generateWormhole(tileMap, STAGE_HEIGHT, STAGE_WIDTH);
            player.addItemToInventory(poisson);
            player.addItemToInventory(wormCollector);
            player.addItemToInventory(pont);
            player.addItemToInventory(esturgeon);
        } else {
            Save.loadMap("Saves/MapSave.txt", tileMap, STAGE_HEIGHT, STAGE_WIDTH);
            Save.loadMapInteract("Saves/MapSaveInteract.txt", tileIsFree, STAGE_HEIGHT, STAGE_WIDTH);
            Save.loadInventory(player, "Saves/InventorySave.txt");
        }
        Save.saveMap("Saves/MapSave.txt", tileMap, STAGE_HEIGHT, STAGE_WIDTH);
        Save.saveMapInteract("Saves/MapSaveInteract.txt", tileIsFree, STAGE_HEIGHT, STAGE_WIDTH);

        // Création du joueur

        sea = new Sea(this, player);

        movement = new Movement(player);

        merch = new Merch(player);
        merch.addItemToInventory(wormCollector);
        merch.addItemToInventory(pont);
        merch.addItemToInventory(poisson);
        merch.addItemToInventory(couteau);
        merch.addItemToInventory(caviar);

        merchDisplay = new MerchDisplay(merch);

        inventoryDisplay = new InventoryDisplay(player, player.getInventory(), merch);
        // Création de la vue du jeu
        gameView = new GameView(this); // Liere la vue à la logique du jeu

        wormhole = new Wormhole(gameView, this, player);

        use = new Use(this, inventoryDisplay);

        select = new Select(player, inventoryDisplay, merchDisplay, merch);

        playerInput = new PlayerInput(gameView, this, player, select, use);

        Save.saveInventory(player, "Saves/InventorySave.txt");
    }

    public void startGame() {
        JFrame frame = new JFrame("Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximiser la fenêtre pour occuper tout l'écran
        frame.add(gameView); // Ajouter la vue du jeu
        frame.setVisible(true);
    }

    // Méthodes pour récupérer la position du joueur
    public int getPlayerX() {
        return player.getPosX();
    }

    public int getPlayerY() {
        return player.getPosY();
    }

    // Accéder à la carte
    public int[][] getTileMap() {
        return tileMap;
    }

    public boolean[][] getTileIsFree() {
        return tileIsFree;
    }

    public Player getPlayer() {
        return player;
    }

    public Movement getMovement() {
        return movement;
    }

    public Sea getSea() {
        return sea;
    }

    public InventoryDisplay getInventoryDisplay() {
        return inventoryDisplay;
    }

    public Merch getMerch() {
        return merch;
    }

    public PlayerInput getPlayerInput() {
        return playerInput;
    }

    public MerchDisplay getMerchDisplay() {
        return merchDisplay;
    }

    public Wormhole getWormhole() {
        return wormhole;

    }

    public Use getUse() {
        return use;

    }
}
