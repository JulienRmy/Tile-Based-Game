package model;

import view.GameView;
import view.InventoryDisplay;
import view.MerchDisplay;

import java.awt.event.MouseEvent;
import java.security.PrivateKey;

import javax.swing.JOptionPane;

import controller.Game;

public class Use {

    private InventoryDisplay inventoryDisplay;
    private Player player;
    private Wormhole wormhole;
    private int [][] tileMap;
    public boolean[][] tileIsFree;


    public InventoryDisplay getInventoryDisplay() {
        return this.inventoryDisplay;
    }

    public void setInventoryDisplay(InventoryDisplay inventoryDisplay) {
        this.inventoryDisplay = inventoryDisplay;
    }

    public Player getPlayer() {
        return this.player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }



   
    

    public Use(Game game, InventoryDisplay inventoryDisplay) {
        this.player = game.getPlayer();
        this.inventoryDisplay = inventoryDisplay;
        this.wormhole = game.getWormhole();
        this.tileMap=game.getTileMap(); 
        this.tileIsFree=game.getTileIsFree();
    }

    public void UseMergeButton(MouseEvent e, GameView gameView) {

        if (inventoryDisplay.getSelectedItem() != null) {
            
            int[] hitboxMerge = inventoryDisplay.getHitboxMerge();
            int[] hitboxUse = inventoryDisplay.getHitboxUse();
            int mouseX = e.getX();
            int mouseY = e.getY();
            if (mouseX >= hitboxMerge[0] && mouseX <= hitboxMerge[0] + hitboxMerge[2] &&
                    mouseY >= hitboxMerge[1] && mouseY <= hitboxMerge[1] + hitboxMerge[3]) {
                        if (inventoryDisplay.getMergeItem()==null) {
                            inventoryDisplay.setMergeItemX(inventoryDisplay.getSelectedItemX()) ;
                            inventoryDisplay.setMergeItemY(inventoryDisplay.getSelectedItemY());
                            inventoryDisplay.setMergeItem(inventoryDisplay.getSelectedItem());
                            inventoryDisplay.setIsMergeVisible(true);
                            System.out.println("merge");
                            
                        }else if (inventoryDisplay.getMergeItem()!=inventoryDisplay.getSelectedItem()) {
                            JOptionPane.showMessageDialog(null, "fusion", "fusion", JOptionPane.WARNING_MESSAGE);
                        }
                        
                    
            } else if (mouseX >= hitboxUse[0] && mouseX <= hitboxUse[0] + hitboxUse[2] &&
                    mouseY >= hitboxUse[1] && mouseY <= hitboxUse[1] + hitboxUse[3]) {

                    if ((inventoryDisplay.getSelectedItem()==player.getItemByName("Pomme")) && wormhole.canDig()) {
                            wormhole.placeWormCollector(inventoryDisplay);
                            if (inventoryDisplay.getSelectedItem().getNumber() > 1) {
                                inventoryDisplay.getSelectedItem().setNumber(inventoryDisplay.getSelectedItem().getNumber() - 1);
                            } else {
                                player.removeItemFromInventory(inventoryDisplay.getSelectedItem());
                            }
                            inventoryDisplay.clearSelection();
                            gameView.repaint();

                    }else if(inventoryDisplay.getSelectedItem()==player.getItemByName("Pont")){   
                        
                        int posy=player.getPosY();
                        int posx=player.getPosX()+1;    
                        System.out.println(posy+" "+posx);   
                        System.out.println(tileMap[posy][posx]);            
                        if (tileMap[posy][posx]==2) {
                            tileMap[posy][posx]=24;
                            tileIsFree[posy][posx]=true;
                            Item item = inventoryDisplay.getSelectedItem();
                            if (item.getNumber()>1) {
                                item.setNumber(item.getNumber()-1);
                            }else player.removeItemFromInventory(item);
                        }else  JOptionPane.showMessageDialog(null, "Le pont doit être utilisé a directement gauche d'un riviére", "Erreur", JOptionPane.WARNING_MESSAGE);

                    }else {
                    
                    // Affifche un message indiquant que l'item ne peut pas être utilisé
                    JOptionPane.showMessageDialog(null, "Cet item ne peut pas être utilisé", "Erreur", JOptionPane.WARNING_MESSAGE);
                }
            } 
        }
        gameView.repaint();
    }
}
