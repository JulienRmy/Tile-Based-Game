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
    public boolean isSmallInventoryVisible = false;

    // Variables pour stocker l'image sélectionnée
    public Image selectedImage = null;
    private String selectedItemName = null;
    private int selectedItemX = 0;
    private int selectedItemY = 0;
    private int selectedItemWidth = 0;
    private int selectedItemHeight = 0;

    private int x;
    private int y;
    private int tileWidth;
    private int tileHeight;
    private int decalageX;
    private int decalageY;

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
        x = (int) (posx + width / 13.0);
        y = (int) (posy + height / 16);
        tileWidth = (int) (width / 13.0);
        tileHeight = (int) (height / 8.0);
        decalageX = (int) (width * 2.0 / 13.0);
        decalageY = (int) (height * 1.5 / 8.0);

        // Dessiner les tuiles de l'inventaire (emplacements vides)
        int count = inventory.size(); // objets de l'inventaires
        int current = 0; // pointeur
        for (int i = 0; i < 5 && current < count; i++) { // colonnes
            for (int j = 0; j < 6 && current < count; j++) { // lignes
                Item currentItem = inventory.get(current); // recupère les objets un par un
                g.drawImage(currentItem.getPicture(), x + decalageX * j, y + decalageY * i, tileWidth, tileHeight,
                        null);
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
        g.setColor(Color.WHITE); // Couleur du texte
        g.setFont(pixelFont); // Appliquer la police et la taille du texte
        g.drawString("X" + nbrPieces, pieceX + pieceWidth + 5, pieceHeight); // Afficher la quantité de pièces
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_E) {
            // Basculer l'état de l'inventaire
            isInventoryVisible = !isInventoryVisible;
            player.setIsAllowedToMove(!player.getIsAllowedToMove());
            gameView.repaint(); // Redessiner la vue du jeu
        }
    }

    // Gestion des clics de souris
    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("Test");
        if (isInventoryVisible || isSmallInventoryVisible) {
            int mouseX = e.getX();
            int mouseY = e.getY();

            // Déterminez les dimensions selon l'état
            int posx = isSmallInventoryVisible ? gameView.getWidth() / 3 : (int) (gameView.getWidth() / 8.0);
            int posy = isSmallInventoryVisible ? gameView.getHeight() / 2 + 80 : (int) (gameView.getHeight() / 8.0);
            int width = isSmallInventoryVisible ? gameView.getWidth() / 3 : (int) (gameView.getWidth() * 3.0 / 4.0);
            int height = isSmallInventoryVisible ? gameView.getHeight() / 3 : (int) (gameView.getHeight() * 3.0 / 4.0);

            x = (int) (posx + width / 13.0);
            y = (int) (posy + height / 16);
            tileWidth = (int) (width / 13.0);
            tileHeight = (int) (height / 8.0);
            decalageX = (int) (width * 2 / 13.0);
            decalageY = (int) (height * 1.5 / 8.0);

            int count = inventory.size(); // Nombre total d'objets dans l'inventaire
            int current = 0; // Index du pointeur
            int i = 0, j = 0;

            while (current < count) {
                int itemX = x + decalageX * j;
                int itemY = y + decalageY * i;

                System.out.println(mouseX + " " + mouseY + "  " + itemX + " " + itemY);

                if (mouseX >= itemX && mouseX <= itemX + tileWidth &&
                        mouseY >= itemY && mouseY <= itemY + tileHeight) {
                    Item clickedItem = inventory.get(current);
                    selectedImage = clickedItem.getPicture();
                    selectedItemName = clickedItem.getName();
                    selectedItemX = itemX;
                    selectedItemY = itemY;
                    selectedItemWidth = tileWidth;
                    selectedItemHeight = tileHeight;

                    System.out.println("Item sélectionné : " + selectedItemName);
                    gameView.repaint();
                    return;
                }

                current++;
                j++;
                if (j == 6) { // Passer à la ligne suivante après 6 colonnes
                    j = 0;
                    i++;
                }
            }
        }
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
            g.drawRect(selectedItemX, selectedItemY, selectedItemWidth - 1, selectedItemHeight - 1);

            // Afficher l'image sélectionnée dans une zone dédiée
            int previewX = 20;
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
                pixelFont = new Font("Arial", Font.BOLD, 10); // Police par défaut si erreur
            }
            g.setColor(Color.WHITE);
            g.drawString(selectedItemName, previewX + selectedItemWidth + 15, previewY + selectedItemHeight / 2);
        }
    }

    public int getNbrPieces() {
        return this.nbrPieces;
    }

    public void setNbrPieces(int nbrPieces) {
        this.nbrPieces = nbrPieces;
    }

    public GameView getGameView() {
        return this.gameView;
    }

    public void setGameView(GameView gameView) {
        this.gameView = gameView;
    }

    public List<Item> getInventory() {
        return this.inventory;
    }

    public void setInventory(List<Item> inventory) {
        this.inventory = inventory;
    }

    public Player getPlayer() {
        return this.player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Merch getMerch() {
        return this.merch;
    }

    public void setMerch(Merch merch) {
        this.merch = merch;
    }

    public boolean isIsInventoryVisible() {
        return this.isInventoryVisible;
    }

    public boolean getIsInventoryVisible() {
        return this.isInventoryVisible;
    }

    public void setIsInventoryVisible(boolean isInventoryVisible) {
        this.isInventoryVisible = isInventoryVisible;
    }

    public boolean isIsSmallInventoryVisible() {
        return this.isSmallInventoryVisible;
    }

    public boolean getIsSmallInventoryVisible() {
        return this.isSmallInventoryVisible;
    }

    public void setIsSmallInventoryVisible(boolean isSmallInventoryVisible) {
        this.isSmallInventoryVisible = isSmallInventoryVisible;
    }

    public Image getSelectedImage() {
        return this.selectedImage;
    }

    public void setSelectedImage(Image selectedImage) {
        this.selectedImage = selectedImage;
    }

    public String getSelectedItemName() {
        return this.selectedItemName;
    }

    public void setSelectedItemName(String selectedItemName) {
        this.selectedItemName = selectedItemName;
    }

    public int getSelectedItemX() {
        return this.selectedItemX;
    }

    public void setSelectedItemX(int selectedItemX) {
        this.selectedItemX = selectedItemX;
    }

    public int getSelectedItemY() {
        return this.selectedItemY;
    }

    public void setSelectedItemY(int selectedItemY) {
        this.selectedItemY = selectedItemY;
    }

    public int getSelectedItemWidth() {
        return this.selectedItemWidth;
    }

    public void setSelectedItemWidth(int selectedItemWidth) {
        this.selectedItemWidth = selectedItemWidth;
    }

    public int getSelectedItemHeight() {
        return this.selectedItemHeight;
    }

    public void setSelectedItemHeight(int selectedItemHeight) {
        this.selectedItemHeight = selectedItemHeight;
    }
}
