package com.github.tcy0903.view.mainpanel;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.net.URL;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.Border;

import com.github.tcy0903.model.User;
import com.github.tcy0903.view.GameFrame;

/**
 * Panel where user can see his/her profile
 */
public class UserPanel extends JPanel {
    private User user;                  // User
    
    private String avatarPath;          // Avatar path
    private JLabel avatarLabel;         // Avatar label
    private AvatarsPanel avatarsPanel;  // Avatars panel
    
    private JLabel nicknameLabel;       // Nickname label
    private JLabel nickname;
    private JButton editNickname;       // Edit nickname Button 

    private JLabel matchLabel;          // Match label
    private JLabel match;
    private JLabel winLabel;            // Win Label
    private JLabel win;
    private JLabel loseLabel;           // Lose label
    private JLabel lose;
    
    private JLabel levelLabel;          // Level label
    private JLabel level;
    
    private JButton save;               // Save button
    private JButton load;               // Load button
    private JFileChooser userFileChooser;   // File chooser
    
    // Avatar size
    private static final int AVATAR_DISPLAY_SIZE = 80;
    
    /**
     * Constructor of UserPanel
     * @param gameFrame
     */
    public UserPanel(GameFrame gameFrame) {
        // Add border
        Border bdOutside = BorderFactory.createEmptyBorder(5, 5, 5, 5);
        Border bdInside = BorderFactory.createTitledBorder("User Profile");
        setBorder(BorderFactory.createCompoundBorder(bdOutside, bdInside));
        
        // User (use correct resource path without "resources/" prefix)
        user = new User("img/Avatars/avatar1.png", "John");
        
        // Avatar
        avatarPath = user.getAvatarPath();
        avatarLabel = createAvatarLabel(avatarPath);
        avatarLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                avatarsPanel.setVisible(true);
            }
        });
        
        avatarsPanel = new AvatarsPanel(this);
        avatarsPanel.setVisible(false);
        
        // Username
        nicknameLabel = new JLabel("Nickname: ");
        nickname = new JLabel(user.getNickname());
        editNickname = new JButton("Edit");
        editNickname.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String newUsername = JOptionPane.showInputDialog(
                                        UserPanel.this,
                                        "Enter new nickname: ");
                if (newUsername != null && !newUsername.isEmpty()) {
                    user.setNickname(newUsername);
                    nickname.setText(user.getNickname());
                }
            }
        });

        // Match data
        matchLabel = new JLabel("Total match: ");
        match = new JLabel(user.getMatch() + "");
        winLabel = new JLabel("Match win: ");
        win = new JLabel(user.getWin() + "");
        loseLabel = new JLabel("Match lose: ");
        lose = new JLabel(user.getLose() + "");
        
        // File chooser: accept only .user files
        userFileChooser = new JFileChooser();
        userFileChooser.addChoosableFileFilter(new UserFileFilter());
        userFileChooser.setAcceptAllFileFilterUsed(false);
        
        // Save and load buttons
        save = new JButton("Save");
        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (userFileChooser.showOpenDialog(gameFrame) == 
                        JFileChooser.APPROVE_OPTION) {
                    try {
                        user.save(userFileChooser.getSelectedFile());
                    } catch (IOException e1) {
                        JOptionPane.showMessageDialog(gameFrame, 
                                "Impossible save on this file.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        load = new JButton("Load");
        load.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (userFileChooser.showOpenDialog(gameFrame) == 
                        JFileChooser.APPROVE_OPTION) {
                    try {
                        user.load(userFileChooser.getSelectedFile());
                        refresh();
                    } catch (IOException e1) {
                        JOptionPane.showMessageDialog(gameFrame, 
                                "Impossible load form this file.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        // Player level
		levelLabel = new JLabel("Level: ");
		level = new JLabel(getLevelText(user.getMatch()));

		// Set layout
		setLayout(new GridBagLayout());

		// Avatar (row 0-1, col 0-1) 
		addComponent(avatarLabel, 0, 0, 2, 2, new Insets(0, 0, 0, 0), GridBagConstraints.CENTER);

		// Avatars Panel (overlay)
		addComponent(avatarsPanel, 1, 0, 2, 2, new Insets(0, 0, 0, 0), GridBagConstraints.CENTER);
        
        // Nickname row
        addComponent(nicknameLabel, 0, 2, 1, 1, new Insets(0, 80, 0, 0), GridBagConstraints.LINE_START);
        addComponent(nickname, 1, 2, 1, 1, new Insets(0, 0, 0, 0), GridBagConstraints.LINE_START);
        addComponent(editNickname, 2, 2, 1, 1, new Insets(0, 0, 0, 0), GridBagConstraints.LINE_START);
        
        // Match data rows
        addComponent(matchLabel, 0, 4, 1, 1, new Insets(0, 80, 0, 0), GridBagConstraints.LINE_START);
        addComponent(match, 1, 4, 1, 1, new Insets(0, 0, 0, 0), GridBagConstraints.LINE_START);
        
        addComponent(winLabel, 0, 5, 1, 1, new Insets(0, 80, 0, 0), GridBagConstraints.LINE_START);
        addComponent(win, 1, 5, 1, 1, new Insets(0, 0, 0, 0), GridBagConstraints.LINE_START);
        
        addComponent(loseLabel, 0, 6, 1, 1, new Insets(0, 80, 0, 0), GridBagConstraints.LINE_START);
        addComponent(lose, 1, 6, 1, 1, new Insets(0, 0, 0, 0), GridBagConstraints.LINE_START);
        
        // Level row
        addComponent(levelLabel, 0, 7, 1, 1, new Insets(0, 80, 0, 0), GridBagConstraints.LINE_START);
        addComponent(level, 1, 7, 1, 1, new Insets(0, 0, 0, 0), GridBagConstraints.LINE_START);
        
        // Save and Load buttons
        addComponent(save, 0, 8, 1, 1, new Insets(0, 0, 0, 0), GridBagConstraints.CENTER);
        addComponent(load, 1, 8, 1, 1, new Insets(0, 0, 0, 0), GridBagConstraints.LINE_END);
    }
    
    /**
     * Helper method to add component with GridBagConstraints
     */
    private void addComponent(java.awt.Component comp, int x, int y, 
                               int width, int height, Insets insets, int anchor) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = width;
        gbc.gridheight = height;
        gbc.weightx = 0.05;
        gbc.weighty = 0.05;
        gbc.insets = insets;
        gbc.anchor = anchor;
        add(comp, gbc);
    }
    
    /**
     * Load image from classpath and scale to specified size
     */
    private ImageIcon loadScaledImage(String resourcePath, int size) {
        URL imageUrl = getClass().getClassLoader().getResource(resourcePath);
        if (imageUrl != null) {
            ImageIcon icon = new ImageIcon(imageUrl);
            Image scaledImg = icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImg);
        }
        System.err.println("Image not found: " + resourcePath);
        return null;
    }
    
    /**
     * Create avatar label with scaled image
     */
    private JLabel createAvatarLabel(String avatarPath) {
        ImageIcon avatarIcon = loadScaledImage(avatarPath, AVATAR_DISPLAY_SIZE);
        JLabel label = new JLabel(avatarIcon);
        label.setHorizontalAlignment(JLabel.CENTER);
        return label;
    }
    
    /**
     * Get level text based on match count
     */
    private String getLevelText(int matchCount) {
        if (matchCount < 10) {
            return "Beginner";
        } else if (matchCount < 25) {
            return "Advanced";
        } else if (matchCount < 50) {
            return "Expert";
        } else {
            return "Master";
        }
    }
    
    /**
     * Refresh labels using user data
     */
    public void refresh() {
        // Update avatar with scaling
        ImageIcon avatarIcon = loadScaledImage(user.getAvatarPath(), AVATAR_DISPLAY_SIZE);
        avatarLabel.setIcon(avatarIcon);

        nickname.setText(user.getNickname());
        match.setText(user.getMatch() + "");
        win.setText(user.getWin() + "");
        lose.setText(user.getLose() + "");
        level.setText(getLevelText(user.getMatch()));
    }
    
    /**
     * Get user
     * @return user
     */
    public User getUser() {
        return user;
    }
    
    /**
     * Set user
     * @param user
     */
    public void setUser(User user) {
        this.user = user;
    }
}
