package model;
import java.util.List;
import java.util.ArrayList; 
import javax.swing.*;

import java.awt.*;

public class Shop {
    private String name;
    private Point location;
    private List<Item> inventory;  // Liste générique d'Item
    private String currency;

    public Shop(String name, Point location, String currency) {
        this.name = name;
        this.location = location;
        this.currency = currency;
        this.inventory = new ArrayList<>();  // Initialisation avec ArrayList
    }

    public void displayInventory() {
        System.out.println("Inventaire du magasin " + name + ":");
        for (Item item : inventory) {
            System.out.println(item.getName() + " - " + item.getPrice() + " " + currency);
        }
    }

    public void addItem(Item item) {
        inventory.add(item);
    }

    public void removeItem(Item item) {
        inventory.remove(item);
    }

    public boolean buyItem(Item item, Player player) {
        if (player.getMoney() >= item.getPrice()) {
            player.decreaseMoney(item.getPrice());
            player.addItemToInventory(item);
            inventory.remove(item);
            return true;
        } else {
            return false;
        }
    }

    public boolean sellItem(Item item, Player player) {
        player.increaseMoney(item.getPrice());
        player.removeItemFromInventory(item);
        inventory.add(item);
        return true;
    }

    public void showInfo() {
        System.out.println("Bienvenue dans le magasin : " + name);
    }
}
