package view;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.IOException;
import javax.swing.*;
import javax.swing.event.MouseInputAdapter;

import java.awt.event.MouseEvent;


import java.util.List;
import model.Item;
import model.Merch;
import model.Player;

import java.awt.event.*;


public class InventoryDisplay extends MouseInputAdapter implements KeyListener {

    private static final Image INVENTAIRE = new ImageIcon("Imports/Inventory/Inventaire.png").getImage();
    private static final Image Piece = new ImageIcon("Imports/Inventory/Piece.png").getImage();
    private int nbrPieces;
    private GameView gameView;
    private List<Item> inventory;
    private Player player;
    private Merch merch;

    public boolean isInventoryVisible = false;

    // Variables pour stocker l'image sélectionnée
    public Image selectedImage = null;
    private String selectedItemName = null;
    private int selectedItemX = 0;
    private int selectedItemY = 0;
    private int selectedItemWidth = 0;
    private int selectedItemHeight = 0;

    public InventoryDisplay(GameView gameView, Player player, Merch merch) {
        this.gameView = gameView;
        this.player = player;
        this.merch = merch;

        gameView.addKeyListener(this);
        gameView.setFocusable(true);
        gameView.addMouseListener(this);
        gameView.requestFocusInWindow();

        nbrPieces = player.getMoney();
        inventory = player.getInventory();
    }

    public void generateInventory(Graphics g, int posx, int posy, int width, int height) {
        g.drawImage(INVENTAIRE, posx, posy, width, height, null);
        int x = (int) Math.round(posx + width / 13.0);
        int y = (int) Math.round(posy+ height/16);
        int tileWidth = (int) Math.round(width / 13.0);
        int tileHeight = (int) Math.round(height / 8.0);
        int decalageX = (int) Math.round(width * 2.0 / 13.0);
        int decalageY = (int) Math.round(height * 1.5 / 8.0);

        // Dessiner les tuiles de l'inventaire (emplacements vides)
        int count = inventory.size();       //objets de l'inventaires
        int current = 0;                    //pointeur
        for (int i = 0; i < 5 && current < count; i++) {        //colonnes
            for (int j = 0; j < 6 && current < count; j++) {    //lignes
                Item currentItem = inventory.get(current);          //recupère les objets un par un
                g.drawImage(currentItem.getPicture(), x + decalageX * j, y + decalageY * i, tileWidth, tileHeight, null);
                current++;
            }
        }

        // Dessiner l'image de la pièce (monnaie)
        int pieceX = 5;  
        int pieceY = 5;  
        int pieceWidth = width / 18;
        int pieceHeight = height / 10;

        // Police personnalisée pour le texte
        Font pixelFont = null;
        try {
            pixelFont = Font.createFont(Font.TRUETYPE_FONT,
                new File("Imports/Fonts/Pixelify_Sans/PixelifySans-VariableFont_wght.ttf"));
            pixelFont = pixelFont.deriveFont(Font.PLAIN, height / 10); // Taille adaptée à l'écran
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            pixelFont = new Font("Arial", Font.BOLD, height / 10); // Police par défaut si erreur
        }

        // Dessiner l'image de la pièce et la quantité
        g.drawImage(Piece, pieceX, pieceY, pieceWidth, pieceHeight, null);
        g.setColor(Color.WHITE);  // Couleur du texte
        g.setFont(pixelFont);  // Appliquer la police et la taille du texte
        g.drawString("X" + nbrPieces, pieceX + pieceWidth + 5, pieceHeight);  // Afficher la quantité de pièces
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_E) {
            // Basculer l'état de l'inventaire
            isInventoryVisible = !isInventoryVisible;
            gameView.repaint(); // Redessiner la vue du jeu
        }
    }
     // Gestion des clics de souris
     @Override
     public void mouseClicked(MouseEvent e) {
        System.out.println("clic");
         if (isInventoryVisible ) {
             int mouseX = e.getX();
             int mouseY = e.getY();
     
             // Position et dimensions de l'inventaire
             int posx = (int) Math.round(gameView.getWidth() / 8.0);
             int posy = (int) Math.round(gameView.getHeight() / 8.0);
             int width = (int) Math.round(gameView.getWidth() * 3.0 / 4.0);
             int height = (int) Math.round(gameView.getHeight() * 3.0 / 4.0);
     
             // Vérifiez si la souris a cliqué sur un item
             for (int i = 0; i < 5; i++) { // Colonnes
                 for (int j = 0; j < 6; j++) { // Lignes
                     int itemX = calculateItemX(j, posx, width);
                     int itemY = calculateItemY(i, posy, height);
                     int itemWidth = calculateTileWidth(width);
                     int itemHeight = calculateTileHeight(height);
     
                     if (mouseX >= itemX && mouseX <= itemX + itemWidth &&
                         mouseY >= itemY && mouseY <= itemY + itemHeight) {
     
                         // Récupération et sélection de l'item cliqué
                         int itemIndex = i * 6 + j;
                         if (itemIndex < inventory.size()) {
                             Item clickedItem = inventory.get(itemIndex);
                             selectedImage = clickedItem.getPicture();
                             selectedItemName = clickedItem.getName();
                             selectedItemX = itemX;
                             selectedItemY = itemY;
                             selectedItemWidth = itemWidth;
                             selectedItemHeight = itemHeight;
     
                             System.out.println("Item sélectionné : " + selectedItemName);
                             gameView.repaint();
                             return;
                         }
                     }
                 }
             }
         }
     }

    // Calcul des positions et tailles des items
    private int calculateItemX(int column, int posx, int width) {
        int x = (int) Math.round(posx + width / 13.0); // Position de départ (bord gauche de l'inventaire)
        int decalageX = (int) Math.round(width * 2.0 / 13.0); // Espacement entre les colonnes
        return x + decalageX * column; // Position en fonction de la colonne
    }

    private int calculateItemY(int row, int posy, int height) {
        int y = (int) Math.round(posy + height / 16.0); // Position de départ (bord haut de l'inventaire)
        int decalageY = (int) Math.round(height * 1.5 / 8.0); // Espacement entre les lignes
        return y + decalageY * row; // Position en fonction de la ligne
    }

    private int calculateTileWidth(int width) {
        return (int) Math.round(width / 13.0); // Largeur d'une tuile
    }

    private int calculateTileHeight(int height) {
        return (int) Math.round(height / 8.0); // Hauteur d'une tuile
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    // Méthode pour dessiner le visuel de l'image cliquée
    public void drawSelectedImage(Graphics g) {
        if (selectedImage != null) {
            // Dessiner un cadre autour de l'image sélectionnée
            g.setColor(Color.RED);
            g.drawRect(selectedItemX - 2, selectedItemY - 2, selectedItemWidth + 4, selectedItemHeight + 4);

            // Afficher l'image sélectionnée dans une zone dédiée
            int previewX =  20;
            int previewY = gameView.getHeight() - selectedItemHeight - 20;
            g.drawImage(selectedImage, previewX, previewY, selectedItemWidth, selectedItemHeight, null);

            // Afficher le nom de l'item
            Font pixelFont = null;
        try {
            pixelFont = Font.createFont(Font.TRUETYPE_FONT,
                new File("Imports/Fonts/Pixelify_Sans/PixelifySans-VariableFont_wght.ttf"));
            pixelFont = pixelFont.deriveFont(Font.PLAIN); // Taille adaptée à l'écran
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            pixelFont = new Font("Arial", Font.BOLD,  10); // Police par défaut si erreur
        }
            g.setColor(Color.WHITE);
            g.drawString(selectedItemName, previewX + selectedItemWidth + 15, previewY+selectedItemHeight/2);
        }
    }
}
