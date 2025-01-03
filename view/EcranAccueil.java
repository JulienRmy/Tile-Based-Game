package view;
import javax.swing.*;

import controller.Game;
import model.Save;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EcranAccueil {
    public static void main(String[] args) {
        // Crée la fenêtre principale
        JFrame frame = new JFrame("Ecran d'Accueil");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Fenêtre en plein écran
        frame.setResizable(false);

        // Panel principal avec une mise en page null pour un positionnement
        // personnalisé
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Dessiner l'image de fond
                ImageIcon fondImage = new ImageIcon("fond.png");
                g.drawImage(fondImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        panel.setLayout(null);

        // Obtenir la taille de l'écran
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        // Calcul des dimensions des boutons en fonction de la taille de l'écran
        int buttonWidth = screenWidth / 6;
        int buttonHeight = screenHeight / 11;

        ImageIcon jouerNewIcon = new ImageIcon("Imports/Boutons/New.png");
        Image jouerNewImage = jouerNewIcon.getImage().getScaledInstance(buttonWidth, buttonHeight, Image.SCALE_SMOOTH);
        JButton jouerNewButton = new JButton(new ImageIcon(jouerNewImage));
        jouerNewButton.setBounds(screenWidth / 2 - buttonWidth / 2, screenHeight / 2 - buttonHeight * 4, buttonWidth, buttonHeight); // Position centré horizontalement et ajusté verticalement
        jouerNewButton.setBorderPainted(false);
        jouerNewButton.setContentAreaFilled(false);
        jouerNewButton.setFocusPainted(false);
        jouerNewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Save.deleteSaves();
                Game game = new Game();
                game.startGame();
                frame.setVisible(false);
            }
        });
        panel.add(jouerNewButton);

        // Bouton "Jouer" avec une image redimensionnée
        ImageIcon jouerIcon = new ImageIcon("Imports/Boutons/Play.png");
        Image jouerImage = jouerIcon.getImage().getScaledInstance(buttonWidth, buttonHeight, Image.SCALE_SMOOTH);
        JButton jouerButton = new JButton(new ImageIcon(jouerImage));
        jouerButton.setBounds(screenWidth / 2 - buttonWidth / 2, screenHeight / 2 - buttonHeight * 2, buttonWidth, buttonHeight); // Position centré horizontalement et ajusté verticalement
        jouerButton.setBorderPainted(false);
        jouerButton.setContentAreaFilled(false);
        jouerButton.setFocusPainted(false);
        jouerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {    
                Game game = new Game();
                game.startGame();
                frame.setVisible(false);
            }
        });
        panel.add(jouerButton);

        // Bouton "Options" avec une image redimensionnée
        ImageIcon optionsIcon = new ImageIcon("Imports/Boutons/Opts.png");
        Image optionsImage = optionsIcon.getImage().getScaledInstance(buttonWidth, buttonHeight, Image.SCALE_SMOOTH);
        JButton optionsButton = new JButton(new ImageIcon(optionsImage));
        optionsButton.setBounds(screenWidth / 2 - buttonWidth / 2, screenHeight / 2, buttonWidth, buttonHeight);
        optionsButton.setBorderPainted(false);
        optionsButton.setContentAreaFilled(false);
        optionsButton.setFocusPainted(false);
        optionsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                /*
                 * Options options = new Options();
                 * options.afficheOption();
                 * frame.setVisible(false);
                 */
            }
        });
        panel.add(optionsButton);

        // Bouton "Quitter" avec une image redimensionnée
        ImageIcon quitterIcon = new ImageIcon("Imports/Boutons/Leave.png");
        Image quitterImage = quitterIcon.getImage().getScaledInstance(buttonWidth, buttonHeight, Image.SCALE_SMOOTH);
        JButton quitterButton = new JButton(new ImageIcon(quitterImage));
        quitterButton.setBounds(screenWidth / 2 - buttonWidth / 2, screenHeight / 2 + buttonHeight * 2, buttonWidth, buttonHeight); // Position centré horizontalement et ajusté verticalement
        quitterButton.setBorderPainted(false);
        quitterButton.setContentAreaFilled(false);
        quitterButton.setFocusPainted(false);
        quitterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        panel.add(quitterButton);

        // Ajouter le panel principal à la fenêtre
        frame.add(panel);
        frame.setVisible(true);
    }
}