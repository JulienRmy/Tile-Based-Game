package model;

import java.awt.Image;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.Timer;

import controller.Game;
import view.GameView;
import view.InventoryDisplay;

public class Wormhole {
    private int[][] tileMap;
    private Player player;
    private List<Hole> activeHoles = new ArrayList<>();
    private Game game;

    private int posx;
    private int posy;

    private int counthole;
    private GameView gameView;

    public Wormhole(GameView gameview, Game game, Player player){ //gameview necessaire ici car actualisation des trous apres le temps ecoulé
        this.tileMap = game.getTileMap();
        this.player= player;
        this.counthole=0;
        this.gameView = gameview;
        this.game = game;
    }

    public boolean canDig(){
        posy=player.getPosY();
        posx=player.getPosX();

        if( tileMap[posy][posx]==21 ){   // sous sois meme
            return true;
        }
        return false;
    }

    public void dig(){
        posy=player.getPosY();
        posx=player.getPosX();

        tileMap[posy][posx]= 22;        //change la tuile en creusé
        System.out.println("DIGDIGDIG");

        Hole hole = new Hole(posx, posy);   //crée et ajoute le trou a la liste
        activeHoles.add(hole);

        Image wor = new ImageIcon("Imports/item/vers-de-terre.png").getImage();
        Item worm = new Item("vers-de-terre", 1, "Bait", 0,1,  wor);
        Item existingItem = player.getItemByName("vers-de-terre");
            
        if (existingItem != null) {
            // Augmente l'argument number de l'item en question si il est deja dans l'inventaire
            existingItem.setNumber(existingItem.getNumber() + 1);
        } else {
            // Ajouter le nouvel item à l'inventaire
            player.addItemToInventory(worm);
        }

        Timer timer = new Timer(10000, event ->{
            // reboucher le trou
            tileMap[hole.gety()][hole.getx()] = 21;
            activeHoles.remove(hole); // supprimer le trou de la liste
            gameView.repaint();
        });
        timer.setRepeats(false);
        timer.start();

    }

    public void placeWormCollector(InventoryDisplay inventoryDisplay){
        if(canDig()){
            WormCollector wormCollector = new WormCollector(game, player);
            
        }
    }
}
