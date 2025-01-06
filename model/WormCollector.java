package model;

import java.awt.Image;
import java.util.TimerTask;

import javax.swing.ImageIcon;
import java.util.Timer;

import controller.Game;

public class WormCollector extends Machine{
    private boolean timerDone = true;

    public WormCollector(Game game, Player player){
        super(game, player);
        
        poseTile();
        haveReward();
    }

    public void poseTile(){ 
        tileMap[posy][posx] = 23;
    }

    public void haveReward(){
        Timer timer = new Timer();

        TimerTask task = new TimerTask(){
            @Override
            public void run() {
                haveItem("vers-de-terre");
            }
        };
        timer.scheduleAtFixedRate(task, 0, 3000);
    }
    
    public void addItemToMachineInventory(){
        Image wor = new ImageIcon("Imports/item/vers-de-terre.png").getImage();
        Item worm = new Item("vers-de-terre", 1, "Bait", 0,1,  wor);
        machineInvent.add(worm);
        System.out.println("WORMWORMWORMWORM");
    }

}
