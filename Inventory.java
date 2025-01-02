import java.awt.*;
import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Inventory {
    private static final Image INVENTAIRE = new ImageIcon("Imports/Inventory/Inventaire.png").getImage();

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

    public static void attachKeyListenerToComponent(JComponent component) {
        component.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_E) {
                    // Basculer l'état de l'inventaire
                    Game.toggleInventory(); // Assurez-vous que Game a une méthode statique toggleInventory()
                    component.repaint(); // Redessiner le panneau
                }
            }
        });
    }
}
