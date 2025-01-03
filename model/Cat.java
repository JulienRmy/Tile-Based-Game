package model;
import javax.swing.*;

import java.awt.*;


public class Cat extends Shop {
    public static Image catImage;   
    public static final int imageWidth=2;
    public static final int imageHeight=1;



    // Constructeur 
    public Cat(String name, Point location, String currency) {
        super(name, location, currency);  // Appel au constructeur de la classe Shop
        loadImage();  // Charge l'image du chat
    }

    // Méthode pour charger l'image du chat
    private void loadImage() {
        catImage = new ImageIcon("Imports/Entity/cat.png").getImage(); 
    }

}
