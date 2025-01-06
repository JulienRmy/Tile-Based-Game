package model;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.Timer;

import controller.Game;

public class WormCollector extends Machine{
    private boolean timerDone = true;

    public WormCollector(Game game, Player player){
        super(game, player);
    }

    public void poseTile(){
        tileMap[posy][posx] = 23;
    }

    public void haveReward(){
        while(true){
            if(timerDone){
                timerDone = false;
                Timer timer = new Timer(10000, event ->{
                    haveItem("vers-de-terre");
                    timerDone = true;
                });
                timer.setRepeats(false);
                timer.start();
            }
        }
    }
    
    public void addItemToMachineInventory(){
        Image wor = new ImageIcon("Imports/Bait/worm.png").getImage();
        Item worm = new Item("vers-de-terre", 1, "Bait", 0,1,  wor);
        machineInvent.add(worm);
        System.out.println("WORMWORMWORMWORM");
    }

}
