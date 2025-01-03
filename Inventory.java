import java.awt.*;
import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.IOException;

public class Inventory extends JFrame implements KeyListener {

    private static final Image INVENTAIRE = new ImageIcon("Imports/Inventory/Inventaire.png").getImage();
    private static final Image Piece = new ImageIcon("Imports/Inventory/Piece.png").getImage();
    public static int nbrPieces = 10;
    private Game gamePanel;

    public boolean isInventoryVisible = false;

    public Inventory(Game gamePanel) {
        this.gamePanel = gamePanel;

        gamePanel.addKeyListener(this);
        gamePanel.setFocusable(true);
        gamePanel.requestFocusInWindow();

    }

    public static void generateInventory(Graphics g, int width, int height) {
        g.drawImage(INVENTAIRE, width / 8, height / 8, width * 3 / 4, height * 3 / 4, null);

        int x = (int) Math.round(width / 8.0 + width * 3.0 / 4.0 / 13.0);
        int y = (int) Math.round(height / 8.0 + height * 3.0 / 4.0 / 8.0 / 2.0);
        int tileWidth = (int) Math.round(width * 3.0 / 4.0 / 13.0);
        int tileHeight = (int) Math.round(height * 3.0 / 4.0 / 8.0);
        int decalageX = (int) Math.round(width * 3.0 * 2.0 / 4.0 / 13.0);
        int decalageY = (int) Math.round(height * 3.0 * 1.5 / 4.0 / 8.0);

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 5; j++) {
                g.drawImage(INVENTAIRE, x + decalageX * i, y + decalageY * j, tileWidth, tileHeight, null);
            }
        }

        // Dessiner la pièce
        int pieceX = 5; // Coordonnée X de la pièce
        int pieceY = 5; // Coordonnée Y de la pièce
        int pieceWidth = width / 18;
        int pieceHeight = height / 10;

        Font pixelFont = null;
        try {
            pixelFont = Font.createFont(Font.TRUETYPE_FONT,
                    new File("Imports/Fonts/Pixelify_Sans/PixelifySans-VariableFont_wght.ttf"));
            pixelFont = pixelFont.deriveFont(Font.PLAIN, height / 10); // Taille adaptée à l'écran
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            pixelFont = new Font("Arial", Font.BOLD, height / 10); // Police par défaut si erreur
        }

        g.drawImage(Piece, pieceX, pieceY, pieceWidth, pieceHeight, null);
        g.setColor(Color.WHITE); // Couleur du texte
        g.setFont(pixelFont); // Police et taille du texte
        g.drawString("X" + nbrPieces, pieceX + pieceWidth + 5,pieceHeight); // Position du texte

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_E) {
            // Basculer l'état de l'inventaire
            isInventoryVisible = !isInventoryVisible; // Assurez-vous que Game a une méthode statique toggleInventory()
            gamePanel.repaint(); // Redessiner le panneau
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
