import java.awt.*;
import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Inventory extends JFrame implements KeyListener{

    private static final Image INVENTAIRE = new ImageIcon("Imports/Inventory/Inventaire.png").getImage();
    private Game gamePanel;

    public boolean isInventoryVisible = false;

    public Inventory(Game gamePanel){
        this.gamePanel=gamePanel;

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
