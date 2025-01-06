package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.swing.ImageIcon;

import model.Merch;
import model.Player;
import model.Item;

public class MerchDisplay {

    private static final Image MERCH = new ImageIcon("Imports/Inventory/Shop.png").getImage();
    private static final Image BUY_IMAGE = new ImageIcon("Imports/Boutons/Buy.png").getImage();
    private static final Image SELL_IMAGE = new ImageIcon("Imports/Boutons/Sell.png").getImage();
    private static final Image SELLS_IMAGE = new ImageIcon("Imports/Boutons/Sells.png").getImage();
    private int[] hitboxBuy = new int[4];
    private int[] hitboxSell = new int[4];
    private int[] hitboxSells = new int[4];
    private int[][] hitboxItemBuy = new int[10][4];
    private boolean isMeerchVisible =false;
    private List<Item> inventory;
    
    public Image selectedImage = null;
    private String selectedItemName = null;
    private int selectedItemX = 0;
    private int selectedItemY = 0;
    public void setHitboxSells(int[] hitboxSells) {
        this.hitboxSells = hitboxSells;
    }

    
   
    public void generateShop(Graphics g, int width, int height) {

        int buttonWidth = width / 9;
        int buttonHeight = height / 16;
        g.drawImage(MERCH, width / 4, height / 20, width  / 2, height  / 2, null);
        g.drawImage(BUY_IMAGE, width / 4  + buttonWidth / 8, height * 9 / 20, buttonWidth, buttonHeight, null);
        g.drawImage(SELL_IMAGE, width / 4  + buttonWidth + buttonWidth *2/9, height * 9 / 20, buttonWidth, buttonHeight, null);
        g.drawImage(SELLS_IMAGE, width / 4  + buttonWidth * 2 + buttonWidth *3/9, height * 9 / 20, buttonWidth, buttonHeight, null);
        hitboxBuy[0] = width / 4  + buttonWidth / 8;
        hitboxSell[0] = width / 4  + buttonWidth + buttonWidth *2/9;
        hitboxSells[0] = width / 4  + buttonWidth * 2 + buttonWidth *3/9;
        hitboxBuy[1] = height * 9 / 20;
        hitboxSell[1] = height * 9 / 20;
        hitboxSells[1] = height * 9 / 20;
        hitboxBuy[2] = buttonWidth;
        hitboxSell[2] = buttonWidth;
        hitboxSells[2] = buttonWidth;
        hitboxBuy[3] = buttonHeight;
        hitboxSell[3] = buttonHeight;
        hitboxSells[3] = buttonHeight;
 
    }

    public void generateShopBuy(Graphics g, int posx, int posy, int width, int height) {
        System.out.println("Test shop");
        int x = (int) (posx + width / 11.0);
        int y = (int) (posy + height / 8);
        int tileWidth = (int) (width / 13.0);
        int tileHeight = (int) (height / 8.0);
        int decalageX = (int) (width / 8.8);
        int decalageY = (int) (height  / 3.0);
        System.out.println(inventory.size());
        // Dessiner les tuiles de l'inventaire (emplacements vides)
        int count = inventory.size(); // objets de l'inventaires
        System.out.println(inventory.size());
        int current = 0; // pointeur
        for (int i = 0; i < 2 && current < count; i++) { // colonnes
            for (int j = 0; j < 5 && current < count; j++) { // lignes
                System.out.println(inventory.get(current));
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
                g.drawString( currentItem.getPrice()+" $", x + decalageX * j ,
                        y + decalageY * i + tileHeight * 20 /11);

                hitboxItemBuy[current][0] = x + decalageX * j;
                hitboxItemBuy[current][1] = y + decalageY * i;
                hitboxItemBuy[current][2] = tileWidth - 1;
                hitboxItemBuy[current][3] = tileHeight - 1;

                current++;
            }
            }
        }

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
    public int[] getHitboxBuy() {
        return this.hitboxBuy;
    }

    public void setHitboxBuy(int[] hitboxBuy) {
        this.hitboxBuy = hitboxBuy;
    }

    public int[] getHitboxSell() {
        return this.hitboxSell;
    }

    public void setHitboxSell(int[] hitboxSell) {
        this.hitboxSell = hitboxSell;
    }

    public boolean isIsMeerchVisible() {
        return this.isMeerchVisible;
    }

    public boolean getIsMeerchVisible() {
        return this.isMeerchVisible;
    }

    public void setIsMeerchVisible(boolean isMeerchVisible) {
        this.isMeerchVisible = isMeerchVisible;
    }

    public int[] getHitboxSells() {
        return this.hitboxSells;
    }

    public void setHitboxItemBuy(int[][] hitboxItemBuy) {
        this.hitboxItemBuy = hitboxItemBuy;
    }

    public int[][] getHitboxItemBuy() {
        return this.hitboxItemBuy;
    }
    
    public List<Item> getInventory() {
        return this.inventory;
    }

    public void setInventory(List<Item> inventory) {
        this.inventory = inventory;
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

    public Item getSelectedItem() {
        return this.selectedItem;
    }

    public void setSelectedItem(Item selectedItem) {
        this.selectedItem = selectedItem;
    }
    private int selectedItemWidth = 0;
    private int selectedItemHeight = 0;
    private Item selectedItem;
    
    public MerchDisplay( Merch merch) {
        inventory = merch.getInventory();

    }
}
