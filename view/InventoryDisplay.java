package view;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.swing.*;

import java.util.List;
import model.Item;
import model.Merch;
import model.Player;

import java.awt.event.*;

public class InventoryDisplay {

    private static final Image INVENTAIRE = new ImageIcon("Imports/Inventory/Inventaire.png").getImage();
    private static final Image Piece = new ImageIcon("Imports/Inventory/Piece.png").getImage();
    private static final Image USE_IMAGE = new ImageIcon("Imports/Boutons/Use.png").getImage();
    private static final Image MERGE_IMAGE = new ImageIcon("Imports/Boutons/Merge.png").getImage();

    private List<Item> inventory;
    private Merch merch;
    private Player player;

    public boolean isInventoryVisible = false;
    public boolean isSmallInventoryVisible = false;
    private boolean isMergeVisible= false;

    // Variables pour stocker l'image sélectionnée
    public Image selectedImage = null;
    private String selectedItemName = null;
    private int selectedItemX = 0;
    private int selectedItemY = 0;
    private int selectedItemWidth = 0;
    private int selectedItemHeight = 0;
    private Item selectedItem;

    public Item mergeItem = null;
    private int mergeItemX = 0;
    private int mergeItemY = 0;

  

    private int[][] hitbox = new int[30][4];

    private int[] hitboxUse = new int[4];
    private int[] hitboxMerge = new int[4];

    public InventoryDisplay(List<Item> inventory) {
        this.inventory = inventory;
    }
    public InventoryDisplay(Player player, List<Item> inventory, Merch merch) {
        this.merch = merch;
        this.inventory = inventory;
        this.player = player;
    }

    public void generateInventory(Graphics g, int posx, int posy, int width, int height, boolean isplayer) {
        g.drawImage(INVENTAIRE, posx, posy, width, height, null);
        int x = (int) (posx + width / 13.0);
        int y = (int) (posy + height / 16);
        int tileWidth = (int) (width / 13.0);
        int tileHeight = (int) (height / 8.0);
        int decalageX = (int) (width * 2.0 / 13.0);
        int decalageY = (int) (height * 1.5 / 8.0);

        // Dessiner les tuiles de l'inventaire (emplacements vides)
        int count = inventory.size(); // objets de l'inventaires
        int current = 0; // pointeur
        for (int i = 0; i < 5 && current < count; i++) { // colonnes
            for (int j = 0; j < 6 && current < count; j++) { // lignes
                Item currentItem = inventory.get(current); // recupère les objets un par un
                g.drawImage(currentItem.getPicture(), x + decalageX * j, y + decalageY * i, tileWidth, tileHeight,
                        null);

                Font pixelFont = null;
                try {
                    pixelFont = Font.createFont(Font.TRUETYPE_FONT,
                            new File("Imports/Fonts/Pixelify_Sans/PixelifySans-VariableFont_wght.ttf"));
                    pixelFont = pixelFont.deriveFont(Font.PLAIN, height / 30); // Taille adaptée à l'écran
                } catch (FontFormatException | IOException e) {
                    e.printStackTrace();
                    pixelFont = new Font("Arial", Font.BOLD, height / 30); // Police par défaut si erreur
                }
                g.setColor(Color.WHITE);
                g.setFont(pixelFont); // Appliquer la police et la taille du texte
                g.drawString("X" + currentItem.getNumber(), x + decalageX * j + tileWidth * 11 / 8,
                        y + decalageY * i + tileHeight / 5);

                hitbox[current][0] = x + decalageX * j;
                hitbox[current][1] = y + decalageY * i;
                hitbox[current][2] = tileWidth - 1;
                hitbox[current][3] = tileHeight - 1;

                current++;
            }
        } 

        // Police personnalisée pour le texte
        Font pixelFont = null;
        try {
            pixelFont = Font.createFont(Font.TRUETYPE_FONT,
                    new File("Imports/Fonts/Pixelify_Sans/PixelifySans-VariableFont_wght.ttf"));
            pixelFont = pixelFont.deriveFont(Font.PLAIN, height / 10); // Taille adaptée à l'écran
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            pixelFont = new Font("Arial", Font.BOLD, height / 10); // Police par défaut si erreur
        }
        
        if(isplayer){
            // Dessiner l'image de la pièce (monnaie)
            int pieceX = 5;
            int pieceY = 5;
            int pieceWidth = width / 18;
            int pieceHeight = height / 10;

            // Dessiner l'image de la pièce et la quantité
            g.drawImage(Piece, pieceX, pieceY, pieceWidth, pieceHeight, null);
            g.setColor(Color.WHITE); // Couleur du texte
            g.setFont(pixelFont); // Appliquer la police et la taille du texte
            g.drawString("X" + player.getMoney(), pieceX + pieceWidth + 5, pieceHeight);
        }
    }

    // Gestion des clics de souris

    // Méthode pour dessiner le visuel de l'image cliquée
    public void drawSelectedImage(GameView gameView, Graphics g) {
        if (selectedImage != null) {
            // Dessiner un cadre autour de l'image sélectionnée
            g.setColor(Color.RED);
            g.drawRect(selectedItemX, selectedItemY, selectedItemWidth, selectedItemHeight);

            // Afficher l'image sélectionnée dans une zone dédiée
            int previewX = 20;
            int previewY = gameView.getHeight() - selectedItemHeight - 20;
            g.drawImage(selectedImage, previewX, previewY, selectedItemWidth, selectedItemHeight, null);

            // Afficher le nom de l'item
            Font pixelFont = null;
            try {
                pixelFont = Font.createFont(Font.TRUETYPE_FONT,
                        new File("Imports/Fonts/Pixelify_Sans/PixelifySans-VariableFont_wght.ttf"));
                pixelFont = pixelFont.deriveFont(Font.PLAIN); // Taille adaptée à l'écran
            } catch (FontFormatException | IOException e) {
                e.printStackTrace();
                pixelFont = new Font("Arial", Font.BOLD, 10); // Police par défaut si erreur
            }
            g.setColor(Color.WHITE);
            g.drawString(selectedItemName, previewX + selectedItemWidth + 15, previewY + selectedItemHeight / 2);
        }
    }


    public void generateSelectMerge(Graphics g){
        System.out.println("Merge3");
        g.setColor(Color.GREEN);
        g.drawRect(mergeItemX+1, mergeItemY+1, selectedItemWidth, selectedItemHeight);
    }


    
    public void generateButtonInventory(Graphics g, int width, int height) {

        int buttonWidth = width / 6;
        int buttonHeight = height / 11;
        g.drawImage(USE_IMAGE, width / 4  + buttonWidth / 8, height / 15, buttonWidth, buttonHeight, null);
        g.drawImage(MERGE_IMAGE, width / 4  + buttonWidth *2, height / 15, buttonWidth, buttonHeight, null);
        hitboxUse[0] = width / 4  + buttonWidth / 8;
        hitboxMerge[0] = width / 4  + buttonWidth *2;
        hitboxUse[1] = height / 15;
        hitboxMerge[1] = height / 15;
        hitboxUse[2] = buttonWidth;
        hitboxMerge[2] = buttonWidth;
        hitboxUse[3] = buttonHeight;
        hitboxMerge[3] = buttonHeight;
 
    }

    public void clearSelection() {
        this.selectedImage = null;
        this.selectedItemName = null;
        this.selectedItemX = 0;
        this.selectedItemY = 0;
        this.selectedItemWidth = 0;
        this.selectedItemHeight = 0;
        this.selectedItem = null;
    }

    public List<Item> getInventory() {
        return this.inventory;
    }

    public void setInventory(List<Item> inventory) {
        this.inventory = inventory;
    }

    public Player getPlayer() {
        return this.player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Merch getMerch() {
        return this.merch;
    }

    public void setMerch(Merch merch) {
        this.merch = merch;
    }

    public boolean isIsInventoryVisible() {
        return this.isInventoryVisible;
    }

    public boolean getIsInventoryVisible() {
        return this.isInventoryVisible;
    }

    public void setIsInventoryVisible(boolean isInventoryVisible) {
        this.isInventoryVisible = isInventoryVisible;
    }

    public boolean isIsSmallInventoryVisible() {
        return this.isSmallInventoryVisible;
    }

    public boolean getIsSmallInventoryVisible() {
        return this.isSmallInventoryVisible;
    }

    public void setIsSmallInventoryVisible(boolean isSmallInventoryVisible) {
        this.isSmallInventoryVisible = isSmallInventoryVisible;
    }

    public Image getSelectedImage() {
        return this.selectedImage;
    }

    public void setSelectedImage(Image selectedImage) {
        this.selectedImage = selectedImage;
    }

    public String getSelectedItemName() {
        return this.selectedItemName;
    }

    public void setSelectedItemName(String selectedItemName) {
        this.selectedItemName = selectedItemName;
    }

    public int getSelectedItemX() {
        return this.selectedItemX;
    }

    public void setSelectedItemX(int selectedItemX) {
        this.selectedItemX = selectedItemX;
    }

    public int getSelectedItemY() {
        return this.selectedItemY;
    }

    public void setSelectedItemY(int selectedItemY) {
        this.selectedItemY = selectedItemY;
    }

    public int getSelectedItemWidth() {
        return this.selectedItemWidth;
    }

    public void setSelectedItemWidth(int selectedItemWidth) {
        this.selectedItemWidth = selectedItemWidth;
    }

    public int getSelectedItemHeight() {
        return this.selectedItemHeight;
    }

    public void setSelectedItemHeight(int selectedItemHeight) {
        this.selectedItemHeight = selectedItemHeight;
    }

    public int[][] getHitBox() {
        return this.hitbox;
    }

    public void setHitBox(int[][] hitbox) {
        this.hitbox = hitbox;
    }

    public Item getSelectedItem() {
        return this.selectedItem;
    }

    public void setSelectedItem(Item selectedItem) {
        this.selectedItem = selectedItem;
    }

    public void setHitboxUse(int[] hitboxUse) {
        this.hitboxUse = hitboxUse;
    }

    public void setHitboxMerge(int[] hitboxMerge) {
        this.hitboxMerge = hitboxMerge;
    }

    public int[] getHitboxUse() {
        return this.hitboxUse ;
    }

    public int[]  getHitboxMerge() {
        return this.hitboxMerge;
    }
    
    public boolean getIsMergeVisible() {
        return this.isMergeVisible;
    }

    public void setIsMergeVisible(boolean isMergeVisible) {
        this.isMergeVisible = isMergeVisible;
    }
    
    public boolean isIsMergeVisible() {
        return this.isMergeVisible;
    }

    public Item getMergeItem() {
        return this.mergeItem;
    }

    public void setMergeItem(Item mergeItem) {
        this.mergeItem = mergeItem;
    }

    public int getMergeItemX() {
        return this.mergeItemX;
    }

    public void setMergeItemX(int mergeItemX) {
        this.mergeItemX = mergeItemX;
    }

    public int getMergeItemY() {
        return this.mergeItemY;
    }

    public void setMergeItemY(int mergeItemY) {
        this.mergeItemY = mergeItemY;
    }

    public int[][] getHitbox() {
        return this.hitbox;
    }

    public void setHitbox(int[][] hitbox) {
        this.hitbox = hitbox;
    }
    
}
