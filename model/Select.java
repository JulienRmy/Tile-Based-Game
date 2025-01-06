package model;

import view.GameView;
import view.InventoryDisplay;
import view.MerchDisplay;

import java.awt.event.MouseEvent;

public class Select {

    private InventoryDisplay inventoryDisplay;
    private MerchDisplay merchDisplay;
    private Player player;
    private Merch merch;

    public Select(Player player, InventoryDisplay inventoryDisplay, MerchDisplay merchDisplay, Merch merch) {
        this.player = player;
        this.inventoryDisplay = inventoryDisplay;
        this.merchDisplay = merchDisplay;
        this.merch = merch;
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
                    inventoryDisplay.setSelectedItem(clickedItem);
                    inventoryDisplay.setSelectedImage(clickedItem.getPicture());
                    inventoryDisplay.setSelectedItemName(clickedItem.getName());
                    inventoryDisplay.setSelectedItemX(hitbox[current][0]);
                    inventoryDisplay.setSelectedItemY(hitbox[current][1]);
                    inventoryDisplay.setSelectedItemWidth(hitbox[current][2]);
                    inventoryDisplay.setSelectedItemHeight(hitbox[current][3]);
                    inventoryDisplay.setSelectedItemHeight(hitbox[current][3]);

                    gameView.repaint();
                    return;
                }
                current++;
            }
        }
    }

    public void selectMerch(MouseEvent e, GameView gameView) {
        if (inventoryDisplay.getSelectedItem() != null) {

            int[] hitboxSell = merchDisplay.getHitboxSell();
            int[] hitboxSells = merchDisplay.getHitboxSells();
            int mouseX = e.getX();
            int mouseY = e.getY();
            if (mouseX >= hitboxSell[0] && mouseX <= hitboxSell[0] + hitboxSell[2] &&
                    mouseY >= hitboxSell[1] && mouseY <= hitboxSell[1] + hitboxSell[3]) {

                System.out.println(inventoryDisplay.getSelectedItem().getPrice());
                player.increaseMoney(inventoryDisplay.getSelectedItem().getPrice());
                if (inventoryDisplay.getSelectedItem().getNumber() > 1) {
                    inventoryDisplay.getSelectedItem().setNumber(inventoryDisplay.getSelectedItem().getNumber() - 1);
                } else {
                    player.removeItemFromInventory(inventoryDisplay.getSelectedItem());
                }
                inventoryDisplay.clearSelection();
                gameView.repaint();
                return;
            } else if (mouseX >= hitboxSells[0] && mouseX <= hitboxSells[0] + hitboxSells[2] &&
                    mouseY >= hitboxSells[1] && mouseY <= hitboxSells[1] + hitboxSells[3]) {

                System.out.println(inventoryDisplay.getSelectedItem().getPrice());
                player.increaseMoney(
                        inventoryDisplay.getSelectedItem().getPrice() * inventoryDisplay.getSelectedItem().getNumber());
                player.removeItemFromInventory(inventoryDisplay.getSelectedItem());
                inventoryDisplay.clearSelection();
                gameView.repaint();
                return;
            }
        } else if (merchDisplay.getSelectedItem() != null) {

            int[] hitboxBuy = merchDisplay.getHitboxBuy();
            int mouseX = e.getX();
            int mouseY = e.getY();
            if (mouseX >= hitboxBuy[0] && mouseX <= hitboxBuy[0] + hitboxBuy[2] &&
                    mouseY >= hitboxBuy[1] && mouseY <= hitboxBuy[1] + hitboxBuy[3]) {
                if (player.getMoney() >= merchDisplay.getSelectedItem().getPrice()) {

                    player.decreaseMoney(merchDisplay.getSelectedItem().getPrice());
                    Item existing = player.getItemByName(merchDisplay.getSelectedItem().getName());

                    if (existing != null) {
                        existing.setNumber(existing.getNumber() + 1);
                    } else {
                        merchDisplay.getSelectedItem().setNumber(1);
                        player.addItemToInventory(merchDisplay.getSelectedItem());
                    }
                }

                // merchDisplay.clearSelection();
                gameView.repaint();
                return;

            }
        }
    }

    public void selectMerchInventory(MouseEvent e, GameView gameView) {
        System.out.println("mfbmebf eiug ");
        int[][] hitboxItemBuy = merchDisplay.getHitboxItemBuy(); // Obtenez toujours la hitbox actuelle
        int mouseX = e.getX();
        int mouseY = e.getY();

        int count = merch.getInventory().size(); // objets de l'inventaire
        int current = 0; // pointeur
        for (int i = 0; i < 2 && current < count; i++) { // colonnes
            for (int j = 0; j < 5 && current < count; j++) { // lignes
                if (mouseX >= hitboxItemBuy[current][0]
                        && mouseX <= hitboxItemBuy[current][0] + hitboxItemBuy[current][2] &&
                        mouseY >= hitboxItemBuy[current][1]
                        && mouseY <= hitboxItemBuy[current][1] + hitboxItemBuy[current][3]) {
                    Item clickedItem = merch.getInventory().get(current);
                    merchDisplay.setSelectedItem(clickedItem);
                    merchDisplay.setSelectedImage(clickedItem.getPicture());
                    merchDisplay.setSelectedItemName(clickedItem.getName());
                    merchDisplay.setSelectedItemX(hitboxItemBuy[current][0]);
                    merchDisplay.setSelectedItemY(hitboxItemBuy[current][1]);
                    merchDisplay.setSelectedItemWidth(hitboxItemBuy[current][2]);
                    merchDisplay.setSelectedItemHeight(hitboxItemBuy[current][3]);
                    merchDisplay.setSelectedItemHeight(hitboxItemBuy[current][3]);
                    System.out.println("testestfesioh");
                    gameView.repaint();
                    return;
                }
                current++;
            }
        }
    }
}