package view;

import java.util.List;

import java.awt.event.MouseEvent;

import model.Item;
import model.Player;
public class Select {
    InventoryDisplay inventoryDisplay;

    private Player player;

    public Select(Player player, InventoryDisplay inventoryDisplay) {
        this.player = player;
        this.inventoryDisplay = inventoryDisplay;
    }

    public void selectInventory(MouseEvent e, GameView gameView) {
        int[][] hitbox = inventoryDisplay.getHitBox(); // Obtenez toujours la hitbox actuelle
        int mouseX = e.getX();
        int mouseY = e.getY();

        int count = player.getInventory().size(); // objets de l'inventaire
        int current = 0; // pointeur
        for (int i = 0; i < 5 && current < count; i++) { // colonnes
            for (int j = 0; j < 6 && current < count; j++) { // lignes
                if (mouseX >= hitbox[current][0] && mouseX <= hitbox[current][0] + hitbox[current][2] &&
                        mouseY >= hitbox[current][1] && mouseY <= hitbox[current][1] + hitbox[current][3]) {
                    Item clickedItem = player.getInventory().get(current);
                    inventoryDisplay.setSelectedImage(clickedItem.getPicture());
                    inventoryDisplay.setSelectedItemName(clickedItem.getName());
                    inventoryDisplay.setSelectedItemX(hitbox[current][0]);
                    inventoryDisplay.setSelectedItemY(hitbox[current][1]);
                    inventoryDisplay.setSelectedItemWidth(hitbox[current][2]);
                    inventoryDisplay.setSelectedItemHeight(hitbox[current][3]);

                    gameView.repaint();
                    return;
                }
                current++;
            }
        }
    }
}
