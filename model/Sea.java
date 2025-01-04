package model;
import view.GameView;

import controller.Game;

import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.Time;
import java.util.Random;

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

        if(tileMap[y+1][x]==9){  //pecher en bas
            return true;
        }
        else if (x - 1 <0|| y + 1 >= tileMap.length){  //attention aux bordures gauche ou droite
            return false;
        }else{
            return (tileMap[y][x+1]==2 || tileMap[y][x+1]==6 || tileMap[y][x+1]==4);  //pecher a gauche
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

                    Random rnd = new Random();
                    int rndTime = rnd.nextInt(2000); //entre 8 et 15s avant d'avoir un poisson

                    Timer timer = new Timer(rndTime, event ->{  //on attend rndTime et on enleve la cinematique
                        getfish();
                        showfishingimage = false;
                        gameView.repaint();
                        player.setIsAllowedToMove(true);      //le joueur peut bouger une fois la cinematique terminée

                    });
                    timer.setRepeats(false);
                    timer.start();
                    break;
            }

            // Rafraîchir l'affichage après l'action
            gameView.repaint();
        }
    }
    public void getfish(){
        Random rnd = new Random();

        switch(rnd.nextInt(1)){
            default: 
                Image picture = new ImageIcon("Imports/fish/bar_commun.png").getImage();
                Item common_bar = new Item("Bar-commun",3, "Fish", 50, picture);
                player.addItemToInventory(common_bar);
                System.out.println("FISHFISHFISHFISHFISH");
            break;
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
