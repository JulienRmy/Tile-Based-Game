package view;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.IOException;
import javax.swing.*;
import java.util.List;
import model.Item;

import model.Player;

public class InventoryDisplay implements KeyListener {

    private static final Image INVENTAIRE = new ImageIcon("Imports/Inventory/Inventaire.png").getImage();
    private static final Image Piece = new ImageIcon("Imports/Inventory/Piece.png").getImage();
    public static int nbrPieces;
    private GameView gameView;
    private List<Item> inventory;
    private Player player;

    public boolean isInventoryVisible = false;

    public InventoryDisplay(GameView gameView, Player player) {
        this.gameView = gameView;
        this.player = player;

        gameView.addKeyListener(this);
        gameView.setFocusable(true);
        gameView.requestFocusInWindow();

        nbrPieces = player.getMoney();
        inventory = player.getInventory();
    }

    public void generateInventory(Graphics g, int width, int height) {
        // Dessiner l'inventaire (image principale)
        g.drawImage(INVENTAIRE, width / 8, height / 8, width * 3 / 4, height * 3 / 4, null);


        int x = (int) Math.round(width / 8.0 + width * 3.0 / 4.0 / 13.0);
        int y = (int) Math.round(height / 8.0 + height * 3.0 / 4.0 / 8.0 / 2.0);
        int tileWidth = (int) Math.round(width * 3.0 / 4.0 / 13.0);
        int tileHeight = (int) Math.round(height * 3.0 / 4.0 / 8.0);
        int decalageX = (int) Math.round(width * 3.0 * 2.0 / 4.0 / 13.0);
        int decalageY = (int) Math.round(height * 3.0 * 1.5 / 4.0 / 8.0);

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
        int pieceX = 5;  // Coordonnée X de la pièce
        int pieceY = 5;  // Coordonnée Y de la pièce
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

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
