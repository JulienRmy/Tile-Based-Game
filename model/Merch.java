package model;

import java.util.ArrayList;
import java.util.List;

import view.InventoryDisplay;

public class Merch{

    
    private Player player;
    private int nbrPieces;
    private InventoryDisplay inventoryDisplay;
    private boolean isMerchVisible = false;
    private List<Item> inventory; 


    public Merch( Player player){
        this.player = player;
        inventory = new ArrayList<Item>();
    }

    public void addItemToInventory(Item item) {
        inventory.add(item);
    }
    
    public Player getPlayer() {
        return this.player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getNbrPieces() {
        return this.nbrPieces;
    }

    public void setNbrPieces(int nbrPieces) {
        this.nbrPieces = nbrPieces;
    }

    public InventoryDisplay getInventoryDisplay() {
        return this.inventoryDisplay;
    }

    public void setInventoryDisplay(InventoryDisplay inventoryDisplay) {
        this.inventoryDisplay = inventoryDisplay;
    }

    public boolean isIsMerchVisible() {
        return this.isMerchVisible;
    }

    public List<Item> getInventory() {
        return this.inventory;
    }

    public void setInventory(List<Item> inventory) {
        this.inventory = inventory;
    }

    
    

    public boolean getIsMerchVisible() {
        return isMerchVisible;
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
