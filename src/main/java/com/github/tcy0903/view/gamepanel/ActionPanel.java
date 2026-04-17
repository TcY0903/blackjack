package com.github.tcy0903.view.gamepanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.Timer;

import com.github.tcy0903.controller.GameController;
import com.github.tcy0903.controller.SoundManager;
import com.github.tcy0903.model.characters.UserPlayer;
import com.github.tcy0903.model.playingcards.Card;
import com.github.tcy0903.model.playingcards.CardRank;

/**
 * Panel where user can take actions
 */
public class ActionPanel extends JPanel {
    private Image bgImg;
    // Card for animation
    private MovingCard[] cards;
    
    // Data from game panel
    private UserPlayer userPlayer;
    private int targetChip;
    private int round;
    private GameController controller;
    // Action buttons
    private JButton hit;
    private JButton doubleDown;
    private JButton split;
    private JButton stand;
    
    private JButton hitSec;
    private JButton doubleDownSec;
    private JButton standSec;
    // Message panel
    private MessagePanel messagePanel;
    
    // Image cache for cards (performance optimization)
    private java.util.Map<String, Image> cardImageCache = new java.util.HashMap<>();
    private Image bustImage;
    private Image chipImage;
    
    /**
     * Constructor of ActionPanel
     */
    public ActionPanel() {
        // Load background from classpath
        bgImg = loadImage("img/Backgrounds/bgAction.png");
        
        // Load static images once
        bustImage = loadImage("img/bust.png");
        chipImage = loadImage("img/chip50.png");
        
        // Moving cards
        cards = new MovingCard[3];
        
        hit = new JButton("Hit");
        hit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                SoundManager.getInstance().delayPlay("audio/deal.wav", 200);
                controller.userTurn("hit");
            }
        });
        doubleDown = new JButton("Double");
        doubleDown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                SoundManager.getInstance().delayPlay("audio/deal.wav", 200);
                controller.userTurn("double");
                hideFirst();
                Timer timer = new Timer(1000, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        ((Timer) e.getSource()).stop();
                        if (userPlayer.hasSplit())
                            showSecond();
                        else
                            messagePanel.setVisible(true);
                    }
                });
                timer.start();
            }
        });
        split = new JButton("Split");
        split.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                SoundManager.getInstance().delayPlay("audio/deal.wav", 200);
                SoundManager.getInstance().delayPlay("audio/deal.wav", 400);
                controller.userTurn("split");
            }
        });
        stand = new JButton("Stand");
        stand.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                hideFirst();
                if (userPlayer.hasSplit())
                    showSecond();
                else
                    messagePanel.setVisible(true);
            }
        });

        hitSec = new JButton("Hit");
        hitSec.setVisible(false);
        hitSec.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                SoundManager.getInstance().delayPlay("audio/deal.wav", 200);
                controller.userTurn("hitSec");
            }
        });
        doubleDownSec = new JButton("Double");
        doubleDownSec.setVisible(false);
        doubleDownSec.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                SoundManager.getInstance().delayPlay("audio/deal.wav", 200);
                controller.userTurn("doubleSec");
                hideSecond();
                Timer timer = new Timer(1000, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        ((Timer) e.getSource()).stop();
                        messagePanel.setVisible(true);
                    }
                });
                timer.start();
            }
        });
        standSec = new JButton("Stand");
        standSec.setVisible(false);
        standSec.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                hideSecond();
                messagePanel.setVisible(true);
            }
        });
        
        messagePanel = new MessagePanel();
        messagePanel.setVisible(false);
        messagePanel.getLabel().setText("Your turn is over");
        messagePanel.getButton().setText("Ok");
        
        // Set layout
        setLayout(null);
        
        hit.setBounds(600, 100, 100, 30);
        doubleDown.setBounds(650, 200, 100, 30);
        split.setBounds(650, 300, 100, 30);
        stand.setBounds(600, 400, 100, 30);
        add(hit);
        add(doubleDown);
        add(split);
        add(stand);
        
        hitSec.setBounds(100, 100, 100, 30);
        doubleDownSec.setBounds(50, 250, 100, 30);
        standSec.setBounds(100, 400, 100, 30);
        add(hitSec);
        add(doubleDownSec);
        add(standSec);
        
        messagePanel.setBounds(200, 175, 400, 150);
        add(messagePanel);
    }
    
    /**
     * Helper method to load image from classpath
     * @param resourcePath path relative to resources folder
     * @return Image object, or null if not found
     */
    private Image loadImage(String resourcePath) {
        URL imageUrl = getClass().getClassLoader().getResource(resourcePath);
        if (imageUrl != null) {
            return new ImageIcon(imageUrl).getImage();
        } else {
            System.err.println("Image not found: " + resourcePath);
            return null;
        }
    }
    
    /**
     * Get card image with caching for performance
     * @param card
     * @return card image
     */
    public Image getCardImage(Card card) {
        String name = card.getSuit().toString();
        if (card.getValue() < 10)
            name += card.getValue();
        else if (card.getRank() == CardRank.Ten)
            name += "10";
        else if (card.getRank() == CardRank.Jack)
            name += "J";
        else if (card.getRank() == CardRank.Queen)
            name += "Q";
        else if (card.getRank() == CardRank.King)
            name += "K";
        else if (card.getRank() == CardRank.Ace)
            name += "A";
        
        String cardPath = "img/PlayingCards/" + name + ".png";
        
        // Check cache first
        if (cardImageCache.containsKey(cardPath)) {
            return cardImageCache.get(cardPath);
        }
        
        // Load and cache
        Image cardImage = loadImage(cardPath);
        if (cardImage != null) {
            cardImageCache.put(cardPath, cardImage);
        }
        return cardImage;
    }
    
    /**
     * Paint background, players, cards and chips
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgImg != null) {
            g.drawImage(bgImg, 0, 0, this.getWidth(), this.getHeight(), this);
        }
        
        if (userPlayer != null) {
            // User chip
            g.setFont(new Font("Arial", 0, 14));
            g.setColor(Color.white);
            g.drawString("Target: " + targetChip, 30, 30);
            g.drawString("Chip: " + userPlayer.getChip(), 30, 60);
            // Round
            g.setFont(new Font("Arial", 0, 18));
            g.drawString("Round: " + round, 700, 30);
            
            // Position: x, y, chip y
            int[] pos = {350, 150, 400};
            
            if (userPlayer.hasSplit()) {
                // First hand points
                g.setFont(new Font("Arial", 0, 20));
                g.setColor(Color.white);
                g.drawString(userPlayer.calPoints(userPlayer.getHand()) + "", pos[0] + 110, pos[1] - 15);
                // First hand cards
                for (int a = 0; a < userPlayer.getHand().size(); a++) {
                    Card card = userPlayer.getHand().get(a);
                    Image img = getCardImage(card);
                    if (img != null) {
                        g.drawImage(img, pos[0] + 75, pos[1] + a * 20, 100, 150, this);
                    }
                }
                if (userPlayer.calPoints(userPlayer.getHand()) > 21 && bustImage != null) {
                    g.drawImage(bustImage, pos[0] + 65, pos[1] + 20, 120, 120, this);
                }
                // First hand chips
                for (int b = 0; b < userPlayer.getBet() / 50; b++) {
                    if (chipImage != null) {
                        g.drawImage(chipImage, pos[0] + 95, pos[2] + b * 5, 50, 50, this);
                    }
                }

                // Second hand points
                g.setFont(new Font("Arial", 0, 20));
                g.setColor(Color.white);
                g.drawString(userPlayer.calPoints(userPlayer.getSecHand()) + "", pos[0] - 40, pos[1] - 15);
                // Second hand cards
                for (int c = 0; c < userPlayer.getSecHand().size(); c++) {
                    Card card = userPlayer.getSecHand().get(c);
                    Image img = getCardImage(card);
                    if (img != null) {
                        g.drawImage(img, pos[0] - 75, pos[1] + c * 20, 100, 150, this);
                    }
                }
                if (userPlayer.calPoints(userPlayer.getSecHand()) > 21 && bustImage != null) {
                    g.drawImage(bustImage, pos[0] - 85, pos[1] + 10, 50, 50, this);
                }
                // Second hand chips
                for (int d = 0; d < userPlayer.getSecBet() / 50; d++) {
                    if (chipImage != null) {
                        g.drawImage(chipImage, pos[0] - 55, pos[2] + d * 5, 50, 50, this);
                    }
                }
            } else {
                // Point
                g.setFont(new Font("Arial", 0, 20));
                g.setColor(Color.white);
                g.drawString(userPlayer.calPoints(userPlayer.getHand()) + "", pos[0] + 35, pos[1] - 15);
                // Hand
                for (int a = 0; a < userPlayer.getHand().size(); a++) {
                    Card card = userPlayer.getHand().get(a);
                    Image img = getCardImage(card);
                    if (img != null) {
                        g.drawImage(img, pos[0], pos[1] + a * 20, 100, 150, this);
                    }
                }
                // Chip
                for (int b = 0; b < userPlayer.getBet() / 50; b++) {
                    if (chipImage != null) {
                        g.drawImage(chipImage, pos[0] + 20, pos[2] + b * 5, 60, 60, this);
                    }
                }
                if (userPlayer.calPoints(userPlayer.getHand()) > 21 && bustImage != null) {
                    g.drawImage(bustImage, pos[0] - 10, pos[1] + 10, 120, 120, this);
                }
            }
        }
        
        // Draw moving cards
        for (int i = 0; i < 3; i++) {
            if (cards[i] != null && cards[i].isVisible() && cards[i].getImage() != null) {
                g.drawImage(cards[i].getImage(), cards[i].getX(), cards[i].getY(), 100, 150, this);
            }
        }
    }
    
    /**
     * Show first hand action buttons
     */
    public void showFirst() {
        hit.setVisible(true);
        doubleDown.setVisible(true);
        split.setVisible(true);
        stand.setVisible(true);
    }
    
    /**
     * Hide first hand action buttons
     */
    public void hideFirst() {
        hit.setVisible(false);
        doubleDown.setVisible(false);
        split.setVisible(false);
        stand.setVisible(false);
    }
    
    /**
     * Show second hand action buttons
     */
    public void showSecond() {
        hitSec.setVisible(true);
        doubleDownSec.setVisible(true);
        standSec.setVisible(true);
    }
    
    /**
     * Hide second hand action buttons
     */
    public void hideSecond() {
        hitSec.setVisible(false);
        doubleDownSec.setVisible(false);
        standSec.setVisible(false);
    }
    
    /**
     * Take data from model
     * @param userPlayer
     * @param targetChip
     * @param round
     * @param controller
     */
    public void takeData(UserPlayer userPlayer, int targetChip, int round,
                        GameController controller) {
        this.userPlayer = userPlayer;
        this.targetChip = targetChip;
        this.round = round;
        this.controller = controller;
        
        if (userPlayer.calPoints(userPlayer.getHand()) > 21) {
            hideFirst();
            if (userPlayer.hasSplit())
                showSecond();
            else
                messagePanel.setVisible(true);
        }
        if (userPlayer.canDoubleDown()) {
            doubleDown.setEnabled(true);
        }
        if (!userPlayer.canDoubleDown()) {
            doubleDown.setEnabled(false);
        }
        if (userPlayer.canSplit()) {
            split.setEnabled(true);
        }
        if (!userPlayer.canSplit()) {
            split.setEnabled(false);
        }

        if (userPlayer.hasSplit() &&
            userPlayer.calPoints(userPlayer.getSecHand()) > 21) {
            hideSecond();
            messagePanel.setVisible(true);
        }
        if (userPlayer.canDoubleDownSec()) {
            doubleDownSec.setEnabled(true);
        }
        if (!userPlayer.canDoubleDownSec()) {
            doubleDownSec.setEnabled(false);
        }
    }
    
    /**
     * Get messagePanel
     * @return messagePanel
     */
    public MessagePanel getMessagePanel() {
        return messagePanel;
    }
    
    /**
     * Get moving cards
     * @return cards
     */
    public MovingCard[] getCards() {
        return cards;
    }
    
    /**
     * Set controller
     * @param controller
     */
    public void setController(GameController controller) {
        this.controller = controller;
    }
}
