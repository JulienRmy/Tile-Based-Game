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


public class Sea {

    private int[][] tileMap;
    private Player player;
    private Image fishingImage= new ImageIcon("fishing.png").getImage();

    private boolean isFishing = false;  //en train de pecher
    private boolean showfishingimage =false;    //cinematique non visible par default

    public Sea( Game game, Player player){
        this.tileMap = game.getTileMap();
        this.player= player;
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
            return (tileMap[y][x+1]==2 || tileMap[y][x+1]==6 || tileMap[y][x+1]==4      //pecher a gauche
                    || tileMap[y][x-1]==5 || tileMap[y][x-1]==3 || tileMap[y][x-1]==2     //pecher a droite
                    || tileMap[y][x+1]==19 || tileMap[y][x-1]==19 || tileMap[y][x+1]==14 || tileMap[y][x-1]== 14  //pecher plage
                    || tileMap[y][x+1]==16|| tileMap[y][x+1]==18|| tileMap[y][x-1]==17|| tileMap[y][x-1]==15
                    );  
        }
    }

    public void fishing(){
        if(!isFishing){  //si le joueur ne peche pas deja

            isFishing=true;
            showfishingimage = true;
            player.setIsAllowedToMove(false);

            Random rnd = new Random();
            int rndTime = rnd.nextInt(6000,10000); //entre 7 et 12s avant d'avoir un poisson

            Timer timer = new Timer(rndTime, event ->{  //on attend rndTime et on enleve la cinematique
                getfish();
                showfishingimage = false;
                player.setIsAllowedToMove(true);      //le joueur peut bouger une fois la cinematique terminée
                isFishing=false;

            });
            timer.setRepeats(false);
            timer.start();
        }
    }

    public void getfish(){
        Random rnd = new Random();

        switch(rnd.nextInt(10)){
            case 0,1,2:   //30% de drop
            Image bar = new ImageIcon("Imports/fish/bar_commun.png").getImage();    // Créer l'image du poisson
            Item common_bar = new Item("Bar-commun", 3, "Fish", 30, 1, bar);        // Créer le poisson
            
            // Recherche l'item
            Item existingBar = player.getItemByName("Bar-commun");
            
            if (existingBar != null) {
                // Augmente l'argument number de l'item en question si il est deja dans l'inventaire
                existingBar.setNumber(existingBar.getNumber() + 1);
            } else {
                // Ajouter le nouvel item à l'inventaire
                player.addItemToInventory(common_bar);
            }
                      //ajout dans l'inventaire 
                System.out.println("FISHFISHFISHFISHFISH");
            break;
            case 3,4,5: //30% de drop
                Image sal = new ImageIcon("Imports/fish/saumon.png").getImage();   
                Item salmon = new Item("Saumon",5, "Fish", 30,1,  sal);   
                Item existingSaumon = player.getItemByName("Saumon");
            
                if (existingSaumon != null) {
                    // Augmente l'argument number de l'item en question si il est deja dans l'inventaire
                    existingSaumon.setNumber(existingSaumon.getNumber() + 1);
                } else {
                    // Ajouter le nouvel item à l'inventaire
                    player.addItemToInventory(salmon);
                }
            break;
            case 6: //10% de drop
                Image puf = new ImageIcon("Imports/fish/puffer.png").getImage();   
                Item puffer = new Item("Poisson-globe",30, "Fish", 10,1,  puf);        
                Item existingPuffer = player.getItemByName("Poisson-globe");
            
                if (existingPuffer != null) {
                    // Augmente l'argument number de l'item en question si il est deja dans l'inventaire
                    existingPuffer.setNumber(existingPuffer.getNumber() + 1);
                } else {
                    // Ajouter le nouvel item à l'inventaire
                    player.addItemToInventory(puffer);
                }
            break;
            case 7,8: //20% de drop
                Image sch = new ImageIcon("Imports/fish/crevette.png").getImage();   
                Item schrimp = new Item("Crevette",1, "Fish", 20,1,  sch);   
                Item existingSchrimp = player.getItemByName("Crevette");
            
                if (existingSchrimp != null) {
                    // Augmente l'argument number de l'item en question si il est deja dans l'inventaire
                    existingSchrimp.setNumber(existingSchrimp.getNumber() + 1);
                } else {
                    // Ajouter le nouvel item à l'inventaire
                    player.addItemToInventory(schrimp);
                }
            break;
            case 9: //10% de drop
                Image est = new ImageIcon("Imports/fish/esturgeon.png").getImage();   
                Item esturgeon = new Item("Esturgeon",50, "Fish", 10,1,  est);   
                Item existingEsturgeon = player.getItemByName("Esturgeon");
            
                if (existingEsturgeon != null) {
                    // Augmente l'argument number de l'item en question si il est deja dans l'inventaire
                    existingEsturgeon.setNumber(existingEsturgeon.getNumber() + 1);
                } else {
                    // Ajouter le nouvel item à l'inventaire
                    player.addItemToInventory(esturgeon);
                }
            break;
        }
    }

    public boolean isShowFishingImage() {
        return showfishingimage;
    }

    public Image getFishingImage() {
        return fishingImage;
    }
    

}
