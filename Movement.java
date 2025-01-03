import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Movement extends JFrame implements KeyListener {
    private int posX = 10;
    private int posY = 10;
    private Game gamePanel;

    private static final int STAGE_WIDTH = 36;
    private static final int STAGE_HEIGHT = 20;

    public Movement(Game gamePanel) {
        this.gamePanel = gamePanel;

        gamePanel.addKeyListener(this);
        gamePanel.setFocusable(true);
        gamePanel.requestFocusInWindow();

    }

    public int getPlayerX() {
        return posX;
    }

    public int getPlayerY() {
        return posY;
    }

    @Override
    public void keyPressed(KeyEvent e) { // detection des touches
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                // deplacement de 0 a GAME_HEIGHT en hauteur
                if (posY - 1 >= 0 && Game.tileIsFree[posY - 1][posX] == true) {
                    posY --;
                }
                break;
            case KeyEvent.VK_LEFT:
                // deplacement de 0 à GAME_WIDTH en largeur
                if (posX - 1 >= 0 && Game.tileIsFree[posY][posX - 1] == true) {
                    posX --;
                }
                break;
            case KeyEvent.VK_RIGHT:
                if (posX + 1 < STAGE_WIDTH && Game.tileIsFree[posY][posX + 1] == true) {
                    posX++;
                }
                break;
            case KeyEvent.VK_DOWN:
                if (posY + 1 < STAGE_HEIGHT && Game.tileIsFree[posY + 1][posX] == true) {
                    posY++;
                }
                break;
        }
        gamePanel.repaint(); // actualisation de la toile

    }

    @Override
    public void keyReleased(KeyEvent e) {
    } // implementations nécessaires meme vides

    @Override
    public void keyTyped(KeyEvent e) {
    }

}