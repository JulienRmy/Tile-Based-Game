package model;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import controller.Game;
import view.GameView;
import view.InventoryDisplay;

public class PlayerInput implements KeyListener{

    private GameView gameView;
    private Game game;
    private Player player;

    private Sea sea;
    private Merch merch;
    private InventoryDisplay inventoryDisplay;

    public PlayerInput(GameView gameView,Game game, Player player){
        this.gameView=gameView;
        this.player=player;
        this.sea=game.getSea();
        this.merch = game.getMerch();
        this.inventoryDisplay = game.getInventoryDisplay();

        
        gameView.addKeyListener(this);
        gameView.setFocusable(true);
        gameView.requestFocusInWindow();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
                case KeyEvent.VK_E:                     //INVENTAIRE
                        // Basculer l'état de l'inventaire
                        inventoryDisplay.setIsInventoryVisible( !inventoryDisplay.getIsInventoryVisible());
                    break;
                case KeyEvent.VK_F: 
                    if(sea.canFish()){          //PECHE
                        sea.fishing();      
                    }
                    if(merch.isMerchNear()){        //MARCHé
                        merch.setIsMerchVisible(true);
                    }
                    break;
                
                case KeyEvent.VK_UP:                                                             //GO UP
                    if (player.canMoveUp(Game.tileIsFree) && player.getIsAllowedToMove()) {
                        player.moveUp();
                    }
                    break;
                case KeyEvent.VK_LEFT:                                                          //GO LEFT
                    if (player.canMoveLeft(Game.tileIsFree) && player.getIsAllowedToMove()) {
                        player.moveLeft();
                    }
                    break;
                case KeyEvent.VK_RIGHT:                                                            //GO RIGHT
                    if (player.canMoveRight(Game.tileIsFree) && player.getIsAllowedToMove()) {
                        player.moveRight();
                    }
                    break;
                case KeyEvent.VK_DOWN:                                                              //GO DOWN
                    if (player.canMoveDown(Game.tileIsFree) && player.getIsAllowedToMove()) {
                        player.moveDown();
                    }
                    break;

        }
        gameView.repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
