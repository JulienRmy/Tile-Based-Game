package view;

import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;

import javax.swing.ImageIcon;

import model.Item;

public class MerchDisplay {

     private static final Image MERCH = new ImageIcon("Imports/Inventory/Shop.png").getImage();
     private static final Image BUY_IMAGE = new ImageIcon("Imports/Boutons/Buy.png").getImage();
    private static final Image SELL_IMAGE = new ImageIcon("Imports/Boutons/Sell.png").getImage();
    private static final Image SELLS_IMAGE = new ImageIcon("Imports/Boutons/Sells.png").getImage();
    private int[] hitboxBuy = new int[4];
    private int[] hitboxSell = new int[4];
    private int[] hitboxSells = new int[4];
    private boolean isMeerchVisible =false;

   
    public void generateShop(Graphics g, int width, int height) {

        int buttonWidth = width / 9;
        int buttonHeight = height / 16;
        g.drawImage(MERCH, width / 4, height / 20, width * 1 / 2, height * 1 / 2, null);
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

    public void setHitboxSells(int[] hitboxSells) {
        this.hitboxSells = hitboxSells;
    }

}
