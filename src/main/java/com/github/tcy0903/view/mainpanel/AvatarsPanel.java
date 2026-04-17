package com.github.tcy0903.view.mainpanel;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Panel contains all avatar image
 */
public class AvatarsPanel extends JPanel {
    private UserPanel userPanel;
    
    // Avatar paths as Strings
    private String[] avatarPaths = {
        "img/Avatars/avatar1.png",
        "img/Avatars/avatar2.png",
        "img/Avatars/avatar3.png",
        "img/Avatars/avatar4.png",
        "img/Avatars/avatar5.png",
        "img/Avatars/avatar6.png",
        "img/Avatars/avatar7.png",
        "img/Avatars/avatar8.png",
        "img/Avatars/avatar9.png"
    };
    
    // JLabels for each avatar
    private JLabel[] avatarLabels = new JLabel[9];

    /**
     * Constructor of AvatarsPanel
     * @param userPanel
     */
    public AvatarsPanel(UserPanel userPanel) {
        this.userPanel = userPanel;
        
        // Create all avatar labels
        for (int i = 0; i < avatarPaths.length; i++) {
            URL imageUrl = getClass().getClassLoader().getResource(avatarPaths[i]);
            if (imageUrl != null) {
                ImageIcon icon = new ImageIcon(imageUrl);
                avatarLabels[i] = new JLabel(icon);
                avatarLabels[i].setPreferredSize(new Dimension(40, 40));
                
                final String path = avatarPaths[i]; // For use in listener
                avatarLabels[i].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        userPanel.getUser().setAvatarPath(path);
                        userPanel.refresh();
                        setVisible(false);
                    }
                });
            } else {
                System.err.println("Avatar not found: " + avatarPaths[i]);
            }
        }
        
        // Setup layout
        setupLayout();
    }
    
    /**
     * Setup layout in 3x3 grid
     */
    private void setupLayout() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.weightx = 0.05;
        gbc.weighty = 0.05;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        int index = 0;
        for (int row = 0; row < 3; row++) {
            gbc.gridy = row;
            for (int col = 0; col < 3; col++) {
                if (index < avatarLabels.length && avatarLabels[index] != null) {
                    gbc.gridx = col;
                    add(avatarLabels[index], gbc);
                }
                index++;
            }
        }
    }
}
