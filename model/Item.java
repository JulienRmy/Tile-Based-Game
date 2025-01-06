package model;

import java.awt.Image;

public class Item {
    private String name;
    private int price;
    private String type;  
    private int rarity;   
    private Image picture;
    private int number; 

    // Constructeur
    public Item(String name, int price, String type, int rarity,int number, Image picture) {
        this.name = name;
        this.price = price;
        this.type = type;
        this.rarity = rarity;
        this.picture=picture;
        this.number=number;
    }

    public String getImagePath(){
        return "Imports/item/"+name+".png";
    }
    
    // Getter pour le nom de l'item
    public String getName() {
        return name;
    }

    // Getter pour le prix de l'item
    public int getPrice() {
        return price;
    }

    // Getter pour le type de l'item
    public String getType() {
        return type;
    }

    public Image getPicture(){
        return picture;
    }

    // Getter pour la rareté de l'item
    public int getRarity() {
        return rarity;
    }

    // Setter pour le nom de l'item
    public void setName(String name) {
        this.name = name;
    }

    // Setter pour le prix de l'item
    public void setPrice(int price) {
        this.price = price;
    }

    // Setter pour le type de l'item
    public void setType(String type) {
        this.type = type;
    }

    // Setter pour la rareté de l'item
    public void setRarity(int rarity) {
        this.rarity = rarity;
    }

    public int getNumber() {
        return number;
    }

    
    public void setNumber(int number) {
        this.number = number;
    }

}
