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

        // Vérification de l'existence d'une sauvegarde
        File saveFile = new File("Saves/MapSave.txt");
        if (!saveFile.exists()) {
            Map.generateFloor(tileMap, STAGE_HEIGHT, STAGE_WIDTH);
            Map.generatePlage(tileMap, STAGE_HEIGHT, STAGE_WIDTH);
            Map.generateMer(tileMap, tileIsFree, STAGE_HEIGHT, STAGE_WIDTH);
            Map.generateRiver(tileMap, tileIsFree, STAGE_HEIGHT, STAGE_WIDTH);
            Map.generateWormhole(tileMap, STAGE_HEIGHT, STAGE_WIDTH);
        } else {
            Save.loadMap("Saves/MapSave.txt", tileMap, STAGE_HEIGHT, STAGE_WIDTH);
            Save.loadMapInteract("Saves/MapSaveInteract.txt", tileIsFree, STAGE_HEIGHT, STAGE_WIDTH);
        }
        Save.saveMap("Saves/MapSave.txt", tileMap ,STAGE_HEIGHT , STAGE_WIDTH);
        Save.saveMapInteract("Saves/MapSaveInteract.txt", tileIsFree ,STAGE_HEIGHT , STAGE_WIDTH);

        // Création du joueur
        player = new Player(3, 3);

        Item poisson =  new Item("Bar-commun", 4, null, 3,3,  new ImageIcon("Imports/fish/bar_commun.png").getImage());
        Item wormCollector = new Item("Pomme", 30, null, 0,2,  new ImageIcon("Imports/machine/pomme.png").getImage());
        player.addItemToInventory(poisson);
        player.addItemToInventory(wormCollector);

        sea = new  Sea(this, player);

        

        movement = new Movement(player);
        
        
        merch = new Merch(player);
        merch.addItemToInventory(wormCollector);
        merch.addItemToInventory(wormCollector);
        merch.addItemToInventory(wormCollector);
        merch.addItemToInventory(wormCollector);
        merch.addItemToInventory(wormCollector);
        merch.addItemToInventory(wormCollector);
        merch.addItemToInventory(wormCollector);
        merch.addItemToInventory(wormCollector);
        merch.addItemToInventory(wormCollector);
        merch.addItemToInventory(poisson);

        merchDisplay = new MerchDisplay( merch);

        
        
        inventoryDisplay = new InventoryDisplay(player, player.getInventory(), merch);
        // Création de la vue du jeu
        gameView = new GameView(this);  // Lier la vue à la logique du jeu
 
        wormhole = new Wormhole(gameView, this, player);

        use = new Use(this, player, inventoryDisplay);
        
        select = new Select(player, inventoryDisplay,merchDisplay, merch);


        playerInput = new PlayerInput(gameView, this, player,select, use);
    }

    public void startGame() {
        JFrame frame = new JFrame("Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximiser la fenêtre pour occuper tout l'écran
        frame.add(gameView);  // Ajouter la vue du jeu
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
    
    public Movement getMovement(){
        return movement;
    }

    public Sea getSea(){
        return sea;
    }

    public InventoryDisplay getInventoryDisplay(){
        return inventoryDisplay;
    }

    public Merch getMerch(){
        return merch;
    }

    public PlayerInput getPlayerInput(){
        return playerInput;
    }


    public MerchDisplay getMerchDisplay() {
        return merchDisplay;
    }

    public Wormhole getWormhole(){
        return wormhole;

    }
    public Use getUse(){
        return use;

    }
}

