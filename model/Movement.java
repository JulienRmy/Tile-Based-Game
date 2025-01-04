package model;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import controller.Game;
import view.GameView;

public class Movement implements KeyListener {

    private Player player;
    private GameView gameView;

    public Movement(GameView gameView, Player player) {
        this.gameView = gameView;
        this.player = player;

        // Ajout du KeyListener pour détecter les mouvements clavier
        gameView.addKeyListener(this);
        gameView.setFocusable(true);
        gameView.requestFocusInWindow();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // Déplacement du joueur en fonction de la touche pressée
        if(player.getIsAllowedToMove()){
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP:
                    if (player.canMoveUp(Game.tileIsFree)) {
                        player.moveUp();
                    }
                    break;
                case KeyEvent.VK_LEFT:
                    if (player.canMoveLeft(Game.tileIsFree)) {
                        player.moveLeft();
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (player.canMoveRight(Game.tileIsFree)) {
                        player.moveRight();
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (player.canMoveDown(Game.tileIsFree)) {
                        player.moveDown();
                    }
                    break;
            }

            // Rafraîchir l'affichage après chaque déplacement
            gameView.repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    // Getter pour récupérer la position du joueur
    public int getPlayerX() {
        return player.getPosX();
    }

    public int getPlayerY() {
        return player.getPosY();
    }
}
