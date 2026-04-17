package com.github.tcy0903.view.startpanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.github.tcy0903.controller.SoundManager;
import com.github.tcy0903.view.GameFrame;

/**
 * Panel which users see when they launch the program
 */
public class StartPanel extends JPanel {
    private Image bgImg;
    private JLabel titleLabel;
    private JLabel subtitleLabel;
    
    public StartPanel(GameFrame gameFrame) {
        loadBackgroundImage();
        
        // Set title
        titleLabel = new JLabel("Black Jack");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 60));
        titleLabel.setForeground(Color.orange);
        
        // Set subtitle
        subtitleLabel = new JLabel("Press anywhere to start");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        subtitleLabel.setForeground(Color.WHITE);
        
        // Click the screen to show mainPanel
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                SoundManager.getInstance().playSound("audio/press1.wav");

                SoundManager.getInstance().stopBGM();
                SoundManager.getInstance().playBGM("audio/bgm2.wav");
                
                gameFrame.setContentPane(gameFrame.getMainPanel());
                gameFrame.revalidate();
                gameFrame.repaint();
            }
        });
        
        // Set layout
        setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 50, 0);
        add(titleLabel, gbc);
        
        gbc.gridy = 2;
        gbc.insets = new Insets(70, 0, 0, 0);
        add(subtitleLabel, gbc);
    }
    
    private void loadBackgroundImage() {
        URL imgUrl = getClass().getClassLoader().getResource("img/Backgrounds/bgStart.png");
        if (imgUrl != null) {
            bgImg = new ImageIcon(imgUrl).getImage();
        } else {
            System.err.println("Background image not found: img/Backgrounds/bgStart.png");
        }
    }
    
    /**
     * Paint background
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgImg != null) {
            g.drawImage(bgImg, 0, 0, this.getWidth(), this.getHeight(), this);
        } else {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, this.getWidth(), this.getHeight());
        }
    }
}