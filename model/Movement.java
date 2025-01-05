package model;

import controller.Game;

public class Movement {

    private Player player;

    public Movement( Player player) {
        this.player = player;
    }


    // Getter pour récupérer la position du joueur
    public int getPlayerX() {
        return player.getPosX();
    }

    public int getPlayerY() {
        return player.getPosY();
    }
}
