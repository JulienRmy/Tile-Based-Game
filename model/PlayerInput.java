package model;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.event.MouseInputAdapter;

import java.awt.event.MouseEvent;
import java.security.PrivateKey;

import controller.Game;
import view.GameView;
import view.InventoryDisplay;
import view.MerchDisplay;

public class PlayerInput extends MouseInputAdapter implements KeyListener {

    private GameView gameView;
    private Game game;
    private Player player;

    private Sea sea;
    private Merch merch;
    private Wormhole wormhole;
    private InventoryDisplay inventoryDisplay;
    private MerchDisplay merchDisplay;
    private Select select;
    private Use use;

    public PlayerInput(GameView gameView, Game game, Player player,Select select, Use use) {
        this.gameView = gameView;
        this.player = player;
        this.sea = game.getSea();
        this.merch = game.getMerch();
        this.inventoryDisplay = game.getInventoryDisplay();
        this.merchDisplay = game.getMerchDisplay();
        this.wormhole = game.getWormhole();
        this.select =select;
        this.use =game.getUse();

        gameView.addKeyListener(this);
        gameView.setFocusable(true);
        gameView.addMouseListener(this);
        gameView.requestFocusInWindow();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_E: // INVENTAIRE
                // Basculer l'état de l'inventaire
                inventoryDisplay.setIsInventoryVisible(!inventoryDisplay.getIsInventoryVisible());
                break;
            case KeyEvent.VK_F:
                if (sea.canFish()) { // PECHE
                    sea.fishing();
                }
                if (merch.isMerchNear()) { // MARCHé
                    inventoryDisplay.clearSelection(); 
                    merch.setIsMerchVisible(!merch.getIsMerchVisible());
                    inventoryDisplay.setIsSmallInventoryVisible(!inventoryDisplay.getIsSmallInventoryVisible());
                    player.setIsAllowedToMove(!player.getIsAllowedToMove());
                }
                if(wormhole.canDig()){   //CREUSE
                    wormhole.dig();
                    gameView.repaint();
                }
                if(player.getMachineAbovePlayer()!=null){
                    gameView.openMachineInvent(player.getMachineAbovePlayer());
                    player.setIsAllowedToMove(!player.getIsAllowedToMove());
                }
                break;

            case KeyEvent.VK_UP: // GO UP
                if (player.canMoveUp(Game.tileIsFree) && player.getIsAllowedToMove()) {
                    player.moveUp();
                }
                break;
            case KeyEvent.VK_LEFT: // GO LEFT
                if (player.canMoveLeft(Game.tileIsFree) && player.getIsAllowedToMove()) {
                    player.moveLeft();
                }
                break;
            case KeyEvent.VK_RIGHT: // GO RIGHT
                if (player.canMoveRight(Game.tileIsFree) && player.getIsAllowedToMove()) {
                    player.moveRight();
                }
                break;
            case KeyEvent.VK_DOWN: // GO DOWN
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

    public void mouseClicked(MouseEvent e) {
        System.out.println("clic");
        if (inventoryDisplay.getIsInventoryVisible() ) {
            select.selectInventory(e, gameView);
            use.UseMergeButton(e,gameView);
            System.out.println(inventoryDisplay.getIsSmallInventoryVisible());
        }else if(inventoryDisplay.getIsSmallInventoryVisible())
            select.selectInventory(e, gameView);
            select.selectMerchInventory(e, gameView);
        if (merchDisplay.getIsMeerchVisible()) {
            select.selectMerch(e, gameView);
        }
    }
}
