import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Movement extends JFrame implements KeyListener{
    private int posX = 10;
    private int posY = 10;
    private Game gamePanel;

    private static final int STAGE_WIDTH = 36;
    private static final int STAGE_HEIGHT = 20;

    public Movement(Game gamePanel){
        this.gamePanel=gamePanel;

        gamePanel.addKeyListener(this);
        gamePanel.setFocusable(true);
        gamePanel.requestFocusInWindow();

    }

    public int getPlayerX(){
        return posX;
    }
    public int getPlayerY(){
        return posY;
    }

    @Override
    public void keyPressed(KeyEvent e){         //detection des touches
        switch (e.getKeyCode()){
            case KeyEvent.VK_UP:                       
                posY = Math.max(0,posY-1);      //deplacement de 0 a GAME_HEIGHT en hauteur
                break;
            case KeyEvent.VK_LEFT:                  //deplacement de 0 à GAME_WIDTH en largeur
                posX= Math.max(0,posX-1);
                break;
            case KeyEvent.VK_RIGHT:              
                if (posX+1<STAGE_WIDTH){
                    posX++;
                }
                break;
            case KeyEvent.VK_DOWN:
                if (posY+1<STAGE_HEIGHT){
                    posY++;
                }
                break;
        }
        gamePanel.repaint();            //actualisation de la toile
        
    }

    @Override
    public void keyReleased(KeyEvent e) {}      //implementations nécessaires meme vides

    @Override
    public void keyTyped(KeyEvent e) {}

    }