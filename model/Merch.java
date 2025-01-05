package model;

import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import controller.Game;
import view.GameView;
import view.InventoryDisplay;

public class Merch{
    private Player player;
    private int nbrPieces;
    private InventoryDisplay inventoryDisplay;
    private boolean isMerchVisible = false;
    private static final Image MERCH = new ImageIcon("Imports/Inventory/Shop.png").getImage();

    
    public Merch( Player player){
        this.player = player;
        this.nbrPieces = player.getMoney();
    }

    public boolean getIsMerchVisible() {
        return isMerchVisible;
    }
    public Image getImage(){
        return MERCH;
    }
    public void setIsMerchVisible(boolean b){
        isMerchVisible=b;
    }
    public boolean isMerchNear(){
        int x =player.getPosX();
        int y = player.getPosY();

        return (y == 1 && (x == 4 || x == 5)); // si le joueur est devant le marché
    }


}
