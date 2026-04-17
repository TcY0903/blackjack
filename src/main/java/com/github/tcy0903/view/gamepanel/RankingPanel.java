package com.github.tcy0903.view.gamepanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.net.URL;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;

import com.github.tcy0903.model.characters.Player;

/**
 * Panel showing player rankings
 */
public class RankingPanel extends JPanel {
    private JLabel[] rankLabels;
    private JLabel[] avatarLabels;
    private JLabel[] nameLabels;
    private JLabel[] chipLabels;
    private JButton nextButton;
    
    private static final int MAX_RANKINGS = 5;
    private static final int AVATAR_SIZE = 50;

    /**
     * Constructor of RankingPanel
     */
    public RankingPanel() {
        // Initialize arrays
        rankLabels = new JLabel[MAX_RANKINGS];
        avatarLabels = new JLabel[MAX_RANKINGS];
        nameLabels = new JLabel[MAX_RANKINGS];
        chipLabels = new JLabel[MAX_RANKINGS];
        
        // Setup border
        Border padding = BorderFactory.createEmptyBorder(5, 5, 5, 5);
        Border line = BorderFactory.createLineBorder(Color.black);
        setBorder(BorderFactory.createCompoundBorder(padding, line));
        
        // Setup layout
        setLayout(new GridBagLayout());
        
        // Add title
        JLabel titleLabel = new JLabel("Ranking");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        addComponent(titleLabel, 0, 0, 4, new Insets(10, 10, 10, 10));
        
        // Add ranking rows
        for (int i = 0; i < MAX_RANKINGS; i++) {
            int rank = i + 1;
            Insets insets = new Insets(10, 10, 0, 0);
            
            rankLabels[i] = createLabel(rank + "", JLabel.RIGHT);
            addComponent(rankLabels[i], 0, rank, 1, insets);
            
            avatarLabels[i] = createLabel("", JLabel.CENTER);
            addComponent(avatarLabels[i], 1, rank, 1, new Insets(10, 0, 0, 0));
            
            nameLabels[i] = createLabel("", JLabel.LEFT);
            addComponent(nameLabels[i], 2, rank, 1, new Insets(10, 0, 0, 0));
            
            chipLabels[i] = createLabel("", JLabel.LEFT);
            addComponent(chipLabels[i], 3, rank, 1, new Insets(10, 0, 0, 10));
        }
        
        // Add next button
        nextButton = new JButton("Next");
        addComponent(nextButton, 0, MAX_RANKINGS + 1, 4, new Insets(10, 10, 10, 10));
    }
    
    /**
     * Helper method to add component with GridBagConstraints
     */
    private void addComponent(JComponent comp, int x, int y, int width, Insets insets) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = width;
        gbc.weightx = 0.05;
        gbc.weighty = 0.05;
        gbc.insets = insets;
        gbc.anchor = x == 0 ? GridBagConstraints.EAST : 
                     (x == 2 ? GridBagConstraints.WEST : GridBagConstraints.CENTER);
        add(comp, gbc);
    }
    
    /**
     * Helper method to create a JLabel
     */
    private JLabel createLabel(String text, int alignment) {
        JLabel label = new JLabel(text);
        label.setHorizontalAlignment(alignment);
        label.setVisible(false);
        return label;
    }
    
    /**
     * Load image from classpath resources
     */
    private ImageIcon loadAvatarImage(String avatarPath, int size) {
        URL imageUrl = getClass().getClassLoader().getResource(avatarPath);
        if (imageUrl != null) {
            ImageIcon icon = new ImageIcon(imageUrl);
            Image scaledImg = icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImg);
        }
        System.err.println("Avatar not found: " + avatarPath);
        return null;
    }
    
    /**
     * Show ranking of players
     * @param players list of players (sorted by rank)
     */
    public void showRanking(List<Player> players) {
        int displayCount = Math.min(players.size(), MAX_RANKINGS);
        
        for (int i = 0; i < displayCount; i++) {
            Player player = players.get(i);
            
            rankLabels[i].setVisible(true);
            
            ImageIcon avatar = loadAvatarImage(player.getAvatarPath(), AVATAR_SIZE);
            if (avatar != null) {
                avatarLabels[i].setIcon(avatar);
            }
            avatarLabels[i].setVisible(true);
            
            nameLabels[i].setText(player.getNickname());
            nameLabels[i].setVisible(true);
            
            chipLabels[i].setText(player.getChip() + " Chip");
            chipLabels[i].setVisible(true);
        }
    }
    
    /**
     * Get next button
     * @return next button
     */
    public JButton getNext() {
        return nextButton;
    }
}
