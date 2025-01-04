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

    private boolean isFishing = false;  //en train de pecher
    private boolean showfishingimage =false;    //cinematique non visible par default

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
                        fishing();
                    break;
            }

            // Rafraîchir l'affichage après l'action
            gameView.repaint();
        }
    }

    public void fishing(){
        if(!isFishing){  //si le joueur ne peche pas deja

            isFishing=true;
            showfishingimage = true;
            gameView.repaint();
            player.setIsAllowedToMove(false);

            Random rnd = new Random();
            int rndTime = rnd.nextInt(6000,10000); //entre 7 et 12s avant d'avoir un poisson

            Timer timer = new Timer(rndTime, event ->{  //on attend rndTime et on enleve la cinematique
                getfish();
                showfishingimage = false;
                gameView.repaint();
                player.setIsAllowedToMove(true);      //le joueur peut bouger une fois la cinematique terminée
                isFishing=false;

            });
            timer.setRepeats(false);
            timer.start();
        }
    }

    public void getfish(){
        Random rnd = new Random();

        switch(rnd.nextInt(4)){
            case 0: 
                Image bar = new ImageIcon("Imports/fish/bar_commun.png").getImage();    //créer l'image du poisson
                Item common_bar = new Item("Bar-commun",3, "Fish", 20, bar);    //créer le poisson
                player.addItemToInventory(common_bar);      //ajout dans l'inventaire 
                System.out.println("FISHFISHFISHFISHFISH");
            break;
            case 1: 
                Image sal = new ImageIcon("Imports/fish/saumon.png").getImage();   
                Item salmon = new Item("Saumon",5, "Fish", 20, sal);   
                player.addItemToInventory(salmon);     
                System.out.println("FISHFISHFISHFISHFISH");
            break;
            case 2: 
                Image puf = new ImageIcon("Imports/fish/puffer.png").getImage();   
                Item puffer = new Item("Poisson-globe",10, "Fish", 20, puf);   
                player.addItemToInventory(puffer);     
                System.out.println("FISHFISHFISHFISHFISH");
            break;
            case 3: 
                Image sch = new ImageIcon("Imports/fish/crevette.png").getImage();   
                Item schrimp = new Item("Crevette",1, "Fish", 20, sch);   
                player.addItemToInventory(schrimp);     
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
