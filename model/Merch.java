package model;

import view.InventoryDisplay;

public class Merch{

    
    private Player player;
    private int nbrPieces;
    private InventoryDisplay inventoryDisplay;
    private boolean isMerchVisible = false;

    
    public Merch( Player player){
        this.player = player;
        this.nbrPieces = player.getMoney();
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
