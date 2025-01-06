package model;

import java.util.ArrayList;
import java.util.List;

public class Player {

    private int posX;
    private int posY;
    private int money;
    private List<Item> inventory;   
    private boolean isallowedtomove = true;

    public Player(int startX, int startY) {
        this.posX = startX;
        this.posY = startY;
        inventory = new ArrayList<Item>();
    }
    
    public Item getItemByName(String itemName) {
        for (Item item : inventory) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                return item;
            }
        }
        return null;
    }

    
    public Machine getMachineAbovePlayer(){
        List<Machine> machines = Machine.getMachines();

        for(Machine machine : machines){
            int machineX = machine.getX();
            int machineY = machine.getY();

            if ((posX==machineX) && (posY == (machineY+1)) ){
                return machine;
            }
        }
        return null; //pas de machine au dessus du joueur
    }
    
    public void setPosX(int posX) {
        this.posX = posX;
    }
    public void setPosY(int posY) {
        this.posY = posY;
    }

    public int getMoney() {
        return money;
    }

    public void increaseMoney(int amount) {
        this.money += amount;
    }

    public void decreaseMoney(int amount) {
        if (this.money >= amount) {
            this.money -= amount;
        }
    }

    public void addItemToInventory(Item item) {
        inventory.add(item);
    }

    public void removeItemFromInventory(Item item) {
        inventory.remove(item);
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public boolean hasItem(Item item) {
        return inventory.contains(item);
    }

    

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public void moveUp() {
        posY--;
    }

    public void moveDown() {
        posY++;
    }

    public void moveLeft() {
        posX--;
    }

    public void moveRight() {
        posX++;
    }

    // Méthodes pour vérifier si le joueur peut se déplacer
    public boolean canMoveUp(boolean[][] tileIsFree) {
        return posY - 1 >= 0 && tileIsFree[posY - 1][posX];
    }

    public boolean canMoveDown(boolean[][] tileIsFree) {
        return posY + 1 < tileIsFree.length && tileIsFree[posY + 1][posX];
    }

    public boolean canMoveLeft(boolean[][] tileIsFree) {
        return posX - 1 >= 0 && tileIsFree[posY][posX - 1];
    }

    public boolean canMoveRight(boolean[][] tileIsFree) {
        return posX + 1 < tileIsFree[0].length && tileIsFree[posY][posX + 1];
    }    

    public boolean getIsAllowedToMove(){
        return isallowedtomove;
    }

    public void setIsAllowedToMove(boolean b){
        this.isallowedtomove = b;
    }
    public void setMoney(int money) {
        this.money = money;
    }
    public void setInventory(List<Item> inventory) {
        this.inventory = inventory;
    }

    public boolean isIsallowedtomove() {
        return this.isallowedtomove;
    }

    public boolean getIsallowedtomove() {
        return this.isallowedtomove;
    }

    public void setIsallowedtomove(boolean isallowedtomove) {
        this.isallowedtomove = isallowedtomove;
    }
}