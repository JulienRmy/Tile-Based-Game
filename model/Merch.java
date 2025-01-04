package model;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import controller.Game;
import view.GameView;

public class Merch extends JPanel implements KeyListener{
    private GameView gameView;
    private Player player;
    private int nbrPieces;
    private boolean isMerchVisible = false;
    private Game game;
    private static final Image MERCH = new ImageIcon("Imports/Inventory/Shop.png").getImage();

    
    public Merch(GameView gameView,Game game, Player player){
        this.gameView = gameView;
        this.player = player;
        this.nbrPieces = player.getMoney();
        this.game=game;

        gameView.addKeyListener(this);
        gameView.setFocusable(true);
        gameView.requestFocusInWindow();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(merchNear()){
            if(e.getKeyCode()==KeyEvent.VK_F){
                isMerchVisible=true;       //active apres depuis GameView la methode openmerch()       
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public boolean getIsMerchVisible(){
        return isMerchVisible;
    }
    public void setIsMerchVisible(boolean b){
        isMerchVisible=b;
    }
    public boolean merchNear(){
        int x =player.getPosX();
        int y = player.getPosY();

        return (y==1 && (x==4 || x==5));  //si le joueur est devant le marché
    }

    public void openmerch(Graphics g, int width, int height){
        g.drawImage(MERCH, width / 8, height / 8, width * 3 / 4, height * 3 / 4, null);
        
    }
}
