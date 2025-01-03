package model;
import view.GameView;

import controller.Game;

import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.Time;

import javax.swing.ImageIcon;
import javax.swing.Timer;


public class Sea implements KeyListener {

    private int[][] tileMap;
    private Player player;
    private GameView gameView;
    private Image fishingImage= new ImageIcon("fishing.png").getImage();

    private boolean showfishingimage =false;

    public Sea(GameView gameView, Game game, Player player){
        this.tileMap = game.getTileMap();
        this.player= player;
        this.gameView = gameView;
        gameView.addKeyListener(this);
        gameView.setFocusable(true);
        gameView.requestFocusInWindow();
    }

    public boolean canFish(){
        int y=player.getPosY();
        int x=player.getPosX();

        if(tileMap[x][y+1]==9 || tileMap[x][y+1]==3 || tileMap[x][y+1]==4){
            return true;
        }
        else if (x - 1 >= tileMap.length || y + 1 >= tileMap[0].length){
            return false;
        }else{
            return (tileMap[x-1][y]==2 || tileMap[x][y+1]==2);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(canFish()){
            switch (e.getKeyCode()) {
                case KeyEvent.VK_B:  //bait fish (attirer les possions pour action instantanée)
                    
                    break;
                case KeyEvent.VK_F:  //pecher action longue
                    showfishingimage = true;
                    gameView.repaint();
                    player.setIsAllowedToMove(false);

                    Timer timer = new Timer(8000, event ->{
                        showfishingimage = false;
                        gameView.repaint();
                        player.setIsAllowedToMove(true);

                    });
                    timer.setRepeats(false);
                    timer.start();
                    break;
            }

            // Rafraîchir l'affichage après l'action
            gameView.repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public boolean isShowFishingImage() {
        return showfishingimage;
    }

    public Image getFishingImage() {
        return fishingImage;
    }
    

}
