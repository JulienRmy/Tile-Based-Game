package view;

import javax.swing.*;

import controller.Game;
import model.*;

import java.awt.*;

public class GameView extends JPanel {

    private static final int STAGE_WIDTH = 36;
    private static final int STAGE_HEIGHT = 20;

    private int[][] tileMap;
    public static boolean[][] tileIsFree;

    private Player player;
    private Movement movement;
    private InventoryDisplay inventoryDisplay;
    private MerchDisplay merchDisplay;
    private Merch merch;
    private Sea sea;
    private Use use;

    private boolean isMachineVisible =false;
    private Machine currentMachine;

    // Images des tuiles
    private Image grassTile = new ImageIcon("Imports/tiles/Grass.png").getImage();
    private Image flowerTile = new ImageIcon("Imports/tiles/Flower.png").getImage();
    private Image riverStraight = new ImageIcon("Imports/tiles/RiverStraight.png").getImage();
    private Image riverLeftToDown = new ImageIcon("Imports/tiles/riverLeftToDown.png").getImage();
    private Image riverRightToDown = new ImageIcon("Imports/tiles/riverRightToDown.png").getImage();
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
    private Image Wormhole = new ImageIcon("Imports/tiles/worm.png").getImage();
    private Image Nowormhole = new ImageIcon("Imports/tiles/noworm.png").getImage();
    private Image Pomme = new ImageIcon("Imports/tiles/machine.png").getImage();
    private Image Bridge = new ImageIcon("Imports/item/pont.png").getImage();

    public GameView(Game game) {
        this.tileMap = game.getTileMap();
        this.tileIsFree = game.getTileIsFree();
        this.player = game.getPlayer();
        this.movement = game.getMovement();

        this.inventoryDisplay = game.getInventoryDisplay();
        this.merchDisplay = game.getMerchDisplay();
        this.merch = game.getMerch();
        this.sea = game.getSea();
        this.use = game.getUse();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Calculer la taille dynamique des tuiles
        int tileWidth = getWidth() / STAGE_WIDTH;
        int tileHeight = getHeight() / STAGE_HEIGHT;

        // Dessiner la carte (les tuiles)
        for (int y = 0; y < STAGE_HEIGHT; y++) {
            for (int x = 0; x < STAGE_WIDTH; x++) {
                int tileType = tileMap[y][x];
                Image tileImage;

                switch (tileType) {
                    case 0:
                        tileImage = grassTile;
                        break;
                    case 1:
                        tileImage = flowerTile;
                        break;
                    case 2:
                        tileImage = riverStraight;
                        break;
                    case 3:
                        tileImage = riverLeftToDown;
                        break;
                    case 4:
                        tileImage = riverRightToDown;
                        break;
                    case 5:
                        tileImage = riverUpToLeft;
                        break;
                    case 6:
                        tileImage = riverUpToRight;
                        break;
                    case 7:
                        tileImage = MerAgite;
                        break;
                    case 8:
                        tileImage = MerCalme;
                        break;
                    case 9:
                        tileImage = PlageMer;
                        break;
                    case 10:
                        tileImage = plage;
                        break;
                    case 11:
                        tileImage = plageCoquillage;
                        break;
                    case 12:
                        tileImage = terrePlage;
                        break;
                    case 13:
                        tileImage = PlageTerreCoquillage;
                        break;
                    case 14:
                        tileImage = RiverStraightPlage;
                        break;
                    case 15:
                        tileImage = riverPlageLeftToDown;
                        break;
                    case 16:
                        tileImage = riverPlageRightToDown;
                        break;
                    case 17:
                        tileImage = riverPlageUpToLeft;
                        break;
                    case 18:
                        tileImage = riverPlageUpToRight;
                        break;
                    case 19:
                        tileImage = RiverStraightPlageTerre;
                        break;
                    case 20:
                        tileImage = RiverEnd;
                        break;
                    case 21:
                        tileImage = Wormhole;
                        break;
                    case 22:
                        tileImage = Nowormhole;
                        break;
                    case 23:
                        tileImage = Pomme;
                        break;
                    case 24:
                        tileImage = Bridge;
                        break;
                    default:
                        tileImage = VoidTile;
                }

                g.drawImage(tileImage, x * tileWidth, y * tileHeight, tileWidth, tileHeight, this);
            }
        }

        // Dessiner le joueur
        int playerX = movement.getPlayerX();
        int playerY = movement.getPlayerY();
        Image crab = new ImageIcon("Imports/Entity/crab.png").getImage();
        g.drawImage(crab, playerX * tileWidth, playerY * tileHeight, tileWidth, tileHeight, this);

        Image cat = new ImageIcon("Imports/Entity/cat.png").getImage(); 
        g.drawImage(cat, 4 * tileWidth, 0, 2 * tileWidth, tileHeight, null);
        tileIsFree[0][4] = false;
        tileIsFree[0][5] = false;  //hitbox chat

        // ecran en train de pecher
        if (sea.isShowFishingImage()) {
            Image fishingImage = sea.getFishingImage();
                int x = (getWidth() - 30*tileWidth) /2;
                int y = (getHeight() - 24*tileHeight) /2 ;
                g.drawImage(fishingImage, x, y,30*tileWidth,24*tileHeight,null);
                repaint();
        }


        if (merch.getIsMerchVisible()) {
            player.setIsAllowedToMove(false);
            openmerch(g, getWidth(), getHeight());
        }

        if (inventoryDisplay.isInventoryVisible) {
            inventoryDisplay.generateInventory(g, getWidth()/6 , getHeight()/6 , getWidth()*2/3, getHeight()*2/3, true);
            inventoryDisplay.generateButtonInventory( g, getWidth(), getHeight());
            if (inventoryDisplay.getIsMergeVisible()) {
                inventoryDisplay.generateSelectMerge(g);
                System.out.println("Merge2");

            }
            if (inventoryDisplay.selectedImage!=null) {
                inventoryDisplay.drawSelectedImage(this, g);
            }
        }

        if(isMachineVisible){
            displayMachineInvent(g, currentMachine);
        }


   Save.saveMap("Saves/MapSave.txt", tileMap, STAGE_HEIGHT, STAGE_WIDTH);
        Save.saveMapInteract("Saves/MapSaveInteract.txt", tileIsFree, STAGE_HEIGHT, STAGE_WIDTH);
        Save.saveInventory(player, "Saves/InventorySave.txt");
        
    }

    public void openmerch(Graphics g, int width, int height) {
        // Dessiner l'image du marché
        merchDisplay.generateShop(g, width, height);
        merchDisplay.generateShopBuy(g, getWidth()/4 , getHeight()/20 , getWidth()/2, getHeight() /2);
        merchDisplay.setIsMeerchVisible(true);
        
    
        // Afficher le mini-inventaire si ce n'est pas déjà visible
        if (!inventoryDisplay.getIsSmallInventoryVisible()) {
            inventoryDisplay.setIsSmallInventoryVisible(true);
        }
    
        // Générer l'inventaire
        inventoryDisplay.generateInventory(g, width / 3, height / 2 + 80, width / 3, height / 3, true);
    
        // Dessiner l'élément sélectionné si applicable
        if (inventoryDisplay.selectedImage != null) {
            inventoryDisplay.drawSelectedImage(this, g);
        }

        if (merchDisplay.selectedImage != null) {
            merchDisplay.drawSelectedImage(this, g);
        }
    }

    public void displayMachineInvent(Graphics g,Machine machine){
        InventoryDisplay machineInvent = new InventoryDisplay(machine.getInventory());
        InventoryDisplay playerInvent = new InventoryDisplay(player.getInventory());
        if (!machineInvent.getIsSmallInventoryVisible()) {
            machineInvent.setIsSmallInventoryVisible(true);
        }
        if (!playerInvent.getIsSmallInventoryVisible()) {
            playerInvent.setIsSmallInventoryVisible(true);
        }
        machineInvent.generateInventory(g, getWidth()/8, getHeight()/3, getWidth() / 3, getHeight() / 3, false);
        playerInvent.generateInventory(g, getWidth()*4/7, getHeight()/3, getWidth() / 3, getHeight() / 3, false);
          
    }

    public void openMachineInvent(Machine machine){
        isMachineVisible = !isMachineVisible;
        currentMachine = machine;
    }
}
