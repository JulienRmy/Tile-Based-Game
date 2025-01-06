package model;

import java.util.ArrayList;
import java.util.List;

import controller.Game;

public abstract class Machine {

    protected int posx;
    protected int posy;

    protected int[][] tileMap;
    protected boolean[][] tileIsFree;
    protected List<Item> machineInvent;
    protected List<Item> playerInvent;
    private static List<Machine> machines = new ArrayList<Machine>();


    public Machine(Game game, Player player){  //machine créer depuis uin if candig et click on use
        this.posx = player.getPosX();
        this.posy = player.getPosY();

        this.tileMap = game.getTileMap();
        this.tileIsFree = game.getTileIsFree();
        tileIsFree[posy][posx] = false;

        this.machineInvent = new ArrayList<Item>();
        this.playerInvent = player.getInventory();   //worm collector

        machines.add(this);
    }

    abstract void poseTile();

    abstract void haveReward();

    abstract void addItemToMachineInventory();

    public void haveItem(String itemName){      //verif si on a sinon crée l'item depuis la classe fille
        Item existingItem = getItemByName(itemName);

        if (existingItem != null) {
            // Augmente l'argument number de l'item en question si il est deja dans l'inventaire
            existingItem.setNumber(existingItem.getNumber() + 1);
            System.out.println(existingItem.getNumber() + 1 +"  "+ this);
        } else {
            // Ajouter le nouvel item à l'inventaire
            addItemToMachineInventory();  
        }
    };

    public List<Item> getInventory(){
        return machineInvent;
    }

    public Item getItemByName(String itemName) {
        for (Item item : machineInvent) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                return item;
            }
        }
        return null;
    }

    public static List<Machine> getMachines(){
        return machines;
    }

    public int getX(){
        return posx;
    }

    public int getY(){
        return posy;
    }
    
}
