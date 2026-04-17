package com.github.tcy0903.view.gamepanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

import com.github.tcy0903.controller.GameController;
import com.github.tcy0903.controller.SoundManager;
import com.github.tcy0903.model.Game;
import com.github.tcy0903.model.characters.AIPlayer;
import com.github.tcy0903.model.characters.Dealer;
import com.github.tcy0903.model.characters.Player;
import com.github.tcy0903.model.characters.UserPlayer;
import com.github.tcy0903.model.playingcards.Card;
import com.github.tcy0903.model.playingcards.CardRank;
import com.github.tcy0903.view.GameFrame;

/**
 * Panel user see when playing black jack
 */
public class GamePanel extends JPanel implements Observer {
    private Image bgImg;                    // Background img
    // Parameters for animation
    private MovingCard[] cards;
    private int[][] pos;
    
    private Observable observable;          // Observable
    // Data from model(observable)
    private List<AIPlayer> players;         // AI players
    private UserPlayer userPlayer;          // User player
    private List<Player> allPlayers;        // All players
    private Dealer dealer;                  // Dealer

    private int round;                      // Round
    private String roundResult;             // Round result
    private String roundResultSec;          // Round result second hand
    private int chipChanged;                // Chip changed in the round
    private int targetChip;                 // Target Chip that user need own
    private List<Player> playersRanking;    // Players' ranking
    
    // Panels
    private MessagePanel messagePanel;      // Message panel
    private MessagePanel messagePanel2;     // Message panel 2
    private MessagePanel messagePanel3;     // Message panel 3
    private MessagePanel messagePanel4;     // Message panel 4
    private MessagePanel messagePanel5;     // Message panel 5
    
    private BetPanel betPanel;              // Bet panel
    private InsurancePanel insurancePanel;  // Insurance panel
    private ActionPanel actionPanel;        // Action panel
    
    private SettlePanel settlePanel;        // Settle panel
    private SettlePanel2 settlePanel2;      // Settle panel
    private RankingPanel rankingPanel;      // Ranking panel
    private EndPanel endPanel;              // End panel

    // Controller
    private GameController controller;
    
    // Image cache for performance
    private Map<String, Image> cardImageCache = new HashMap<>();
    private Image bustImage;
    private Image chipImage;
    private Image dealerAvatarImage;
    private Image cardBackImage;

    /**
     * Constructor of GamePanel
     * @param gameFrame
     */
    public GamePanel(GameFrame gameFrame) {
        // Load background from classpath
        bgImg = loadImage("img/Backgrounds/bgGame.png");
        
        // Load static images once
        bustImage = loadImage("img/bust.png");
        chipImage = loadImage("img/chip50.png");
        dealerAvatarImage = loadImage("img/Avatars/dealer.png");
        cardBackImage = loadImage("img/PlayingCards/Back.png");
        
        // Moving cards
        cards = new MovingCard[5];
        pos = new int[][] { {610, 195},
                            {500, 255},
                            {377, 285},
                            {255, 255},
                            {145, 195} };
        
        // Message: game start
        messagePanel = new MessagePanel();
        messagePanel.getLabel().setText("Are you ready?");
        messagePanel.getButton().setText("Go!");
        messagePanel.getButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                messagePanel.setVisible(false);
                controller.newRound();
            }
        });
        // Message: dealer has Black Jack
        messagePanel2 = new MessagePanel();
        messagePanel2.setVisible(false);
        messagePanel2.getLabel().setText("Dealer has Blackjack");
        messagePanel2.getButton().setText("Ok");
        messagePanel2.getButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                messagePanel2.setVisible(false);
                settlePanel.showResult(roundResult, roundResultSec, dealer, userPlayer);
                settlePanel.setVisible(true);
            }
        });
        // Message: dealer don't have Black Jack
        messagePanel3 = new MessagePanel();
        messagePanel3.setVisible(false);
        messagePanel3.getLabel().setText("Dealer doesn't have Blackjack");
        messagePanel3.getButton().setText("Ok");
        messagePanel3.getButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                messagePanel3.setVisible(false);
                controller.playersTurn();
            }
        });
        // Message: user turn
        messagePanel4 = new MessagePanel();
        messagePanel4.setVisible(false);
        messagePanel4.getLabel().setText("Now is your turn");
        messagePanel4.getButton().setText("Go!");
        messagePanel4.getButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                messagePanel4.setVisible(false);
                actionPanel.takeData(userPlayer, targetChip, round, controller);
                actionPanel.showFirst();
                actionPanel.hideSecond();
                actionPanel.getMessagePanel().setVisible(false);
                actionPanel.setVisible(true);
            }
        });
        // Message: user out game
        messagePanel5 = new MessagePanel();
        messagePanel5.setVisible(false);
        messagePanel5.getLabel().setText("You don't have enough chip for playing");
        messagePanel5.getButton().setText("Out game");
        messagePanel5.getButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                messagePanel5.setVisible(false);
                messagePanel.setVisible(true);
                gameFrame.getMainPanel().getUserPanel().getUser().addLoseMatch();
                gameFrame.getMainPanel().getUserPanel().refresh();

                SoundManager.getInstance().stopBGM();
                SoundManager.getInstance().playBGM("audio/bgm2.wav");
                gameFrame.setContentPane(gameFrame.getMainPanel());
            }
        });
        
        betPanel = new BetPanel();
        betPanel.setPreferredSize(new Dimension(300, 100));
        betPanel.setVisible(false);
        betPanel.getBetBtn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                // Check if user has enough chip to bet
                if (betPanel.getBetValue() <= userPlayer.getChip()) {
                    betPanel.setVisible(false);
                    controller.placeBet(betPanel.getBetValue());
                    Timer timer = new Timer(1000, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            ((Timer) e.getSource()).stop();
                            controller.dealInitialCards();
                        }
                    });
                    timer.start();
                } else {
                    JOptionPane.showMessageDialog(gameFrame, "You don't have enough chip.", "Ops",
                                                  JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        
        insurancePanel = new InsurancePanel();
        insurancePanel.setPreferredSize(new Dimension(300, 100));
        insurancePanel.setVisible(false);
        insurancePanel.getYes().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                insurancePanel.setVisible(false);
                controller.takeInsurance(true);
            }
        });
        insurancePanel.getNo().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                insurancePanel.setVisible(false);
                controller.takeInsurance(false);
            }
        });
        
        actionPanel = new ActionPanel();
        actionPanel.setVisible(false);
        actionPanel.getMessagePanel().getButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actionPanel.setVisible(false);
                actionPanel.getMessagePanel().setVisible(false);
                controller.dealerTurn();
            }
        });
        
        settlePanel = new SettlePanel();
        settlePanel.setVisible(false);
        settlePanel.getNext().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                settlePanel.setVisible(false);
                settlePanel2.showResult(userPlayer, chipChanged, targetChip);
                if (round >= 5) {
                    settlePanel2.getQuit().setVisible(false);
                }
                settlePanel2.setVisible(true);
            }
        });
        settlePanel2 = new SettlePanel2();
        settlePanel2.setVisible(false);
        settlePanel2.getQuit().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                // Quit game dialog
                int action = JOptionPane.showConfirmDialog(
                        gameFrame,
                        "Quit counts as a failure.\n Do you want to quit?",
                        "Quit",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.QUESTION_MESSAGE);
                if (action == JOptionPane.OK_OPTION) {
                    settlePanel2.setVisible(false);
                    messagePanel.setVisible(true);
                    gameFrame.getMainPanel().getUserPanel().getUser().addLoseMatch();
                    gameFrame.getMainPanel().getUserPanel().refresh();

                    SoundManager.getInstance().stopBGM();
                    SoundManager.getInstance().playBGM("audio/bgm2.wav");
                    gameFrame.setContentPane(gameFrame.getMainPanel());
                }
            }
        });
        settlePanel2.getNext().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                settlePanel2.setVisible(false);
                if (userPlayer.getChip() < 50) {
                    messagePanel5.setVisible(true);
                } else if (round < 5) {
                    controller.newRound();
                } else if (round >= 5 && players.size() == 0) {
                    endPanel.showResult(targetChip, userPlayer.getChip());
                    endPanel.setVisible(true);
                } else if (round >= 5 && players.size() > 0) {
                    controller.ranking();
                    rankingPanel.showRanking(playersRanking);
                    rankingPanel.setVisible(true);
                }
            }
        });
        
        rankingPanel = new RankingPanel();
        rankingPanel.setVisible(false);
        rankingPanel.getNext().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                rankingPanel.setVisible(false);
                endPanel.showResult(targetChip, userPlayer.getChip());
                endPanel.setVisible(true);
            }
        });
        
        endPanel = new EndPanel();
        endPanel.setVisible(false);
        endPanel.getBack().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.getInstance().playSound("audio/press3.wav");
                endPanel.setVisible(false);
                messagePanel.setVisible(true);
                if (targetChip > userPlayer.getChip()) {
                    gameFrame.getMainPanel().getUserPanel().getUser().addLoseMatch();
                } else {
                    gameFrame.getMainPanel().getUserPanel().getUser().addWinMatch();
                }
                gameFrame.getMainPanel().getUserPanel().refresh();
                
                SoundManager.getInstance().stopBGM();
                SoundManager.getInstance().playBGM("audio/bgm2.wav");
                gameFrame.setContentPane(gameFrame.getMainPanel());
            }
        });
        
        // Set layout
        setLayout(null);
        messagePanel.setBounds(200, 175, 400, 150);
        add(messagePanel);
        
        messagePanel2.setBounds(200, 175, 400, 150);
        add(messagePanel2);
        
        messagePanel3.setBounds(200, 175, 400, 150);
        add(messagePanel3);
        
        messagePanel4.setBounds(200, 175, 400, 150);
        add(messagePanel4);
        
        messagePanel5.setBounds(200, 175, 400, 150);
        add(messagePanel5);

        betPanel.setBounds(200, 175, 400, 150);
        add(betPanel);

        insurancePanel.setBounds(200, 175, 400, 150);
        add(insurancePanel);
        
        actionPanel.setBounds(0, 0, 800, 600);
        add(actionPanel);
        
        settlePanel.setBounds(200, 175, 400, 200);
        add(settlePanel);
        
        settlePanel2.setBounds(200, 175, 400, 200);
        add(settlePanel2);
        
        rankingPanel.setBounds(200, 100, 400, 400);
        add(rankingPanel);
        
        endPanel.setBounds(200, 175, 400, 200);
        add(endPanel);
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
     * Get card image with caching
     * @param card
     * @return card's image
     */
    public Image getCardImage(Card card) {
        String name = card.getSuit().toString();
        if (card.getValue() < 10) {
            name += card.getValue();
        } else if (card.getRank() == CardRank.Ten) {
            name += "10";
        } else if (card.getRank() == CardRank.Jack) {
            name += "J";
        } else if (card.getRank() == CardRank.Queen) {
            name += "Q";
        } else if (card.getRank() == CardRank.King) {
            name += "K";
        } else if (card.getRank() == CardRank.Ace) {
            name += "A";
        }
        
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
     * Get player avatar image from path
     * @param avatarPath path to avatar (e.g., "img/Avatars/avatar1.png")
     * @return avatar image
     */
    private Image getAvatarImage(String avatarPath) {
        return loadImage(avatarPath);
    }
    
    /**
     * Paint background, players, dealer, cards and chips
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgImg != null) {
            g.drawImage(bgImg, 0, 0, this.getWidth(), this.getHeight(), this);
        }

        // Paint players and dealer
        if (allPlayers != null) {
            // User chip
            g.setFont(new Font("Arial", 0, 14));
            g.setColor(Color.white);
            g.drawString("Target: " + targetChip, 30, 30);
            g.drawString("Chip: " + userPlayer.getChip(), 30, 60);
            // Round
            g.setFont(new Font("Arial", 0, 18));
            g.drawString("Round: " + round, 700, 30);
            
            // Paint players
            for (int i = 0; i < allPlayers.size(); i++) {
                Player player = allPlayers.get(i);
                // Position:     x,  y,  chip y
                int[][] pos = {{610, 195, 265},
                               {500, 255, 325},
                               {377, 285, 345},
                               {255, 255, 325},
                               {145, 195, 265}};
                // Hands and bets
                if (player.hasSplit()) {
                    // First hand
                    for (int a = 0; a < player.getHand().size(); a++) {
                        Card card = player.getHand().get(a);
                        Image img = getCardImage(card);
                        if (img != null) {
                            g.drawImage(img, pos[i][0] + 20, pos[i][1] + a * 7, 30, 45, this);
                        }
                    }
                    for (int b = 0; b < player.getBet() / 50; b++) {
                        if (chipImage != null) {
                            g.drawImage(chipImage, pos[i][0] + 25, pos[i][2] + b * 2, 20, 20, this);
                        }
                    }
                    if (player.calPoints(player.getHand()) > 21 && bustImage != null) {
                        g.drawImage(bustImage, pos[i][0] + 10, pos[i][1] + 10, 50, 50, this);
                    }
                    // Second hand
                    for (int c = 0; c < player.getSecHand().size(); c++) {
                        Card card = player.getSecHand().get(c);
                        Image img = getCardImage(card);
                        if (img != null) {
                            g.drawImage(img, pos[i][0] - 20, pos[i][1] + c * 7, 30, 45, this);
                        }
                    }
                    for (int d = 0; d < player.getSecBet() / 50; d++) {
                        if (chipImage != null) {
                            g.drawImage(chipImage, pos[i][0] - 15, pos[i][2] + d * 2, 20, 20, this);
                        }
                    }
                    if (player.calPoints(player.getSecHand()) > 21 && bustImage != null) {
                        g.drawImage(bustImage, pos[i][0] - 30, pos[i][1] + 10, 50, 50, this);
                    }
                } else {
                    // Hand
                    for (int e = 0; e < player.getHand().size(); e++) {
                        Card card = player.getHand().get(e);
                        Image img = getCardImage(card);
                        if (img != null) {
                            g.drawImage(img, pos[i][0], pos[i][1] + e * 7, 30, 45, this);
                        }
                    }
                    for (int f = 0; f < player.getBet() / 50; f++) {
                        if (chipImage != null) {
                            g.drawImage(chipImage, pos[i][0] + 5, pos[i][2] + f * 2, 20, 20, this);
                        }
                    }
                    if (player.calPoints(player.getHand()) > 21 && bustImage != null) {
                        g.drawImage(bustImage, pos[i][0] - 10, pos[i][1] + 10, 50, 50, this);
                    }
                }
                // Avatar
                Image avatar = getAvatarImage(player.getAvatarPath());
                if (avatar != null) {
                    g.drawImage(avatar, 670 - i * 155, 430, 80, 80, this);
                }
                g.setFont(new Font("Arial", 0, 14));
                g.setColor(Color.white);
                if (player.equals(userPlayer)) {
                    g.setColor(Color.yellow);
                }
                g.drawString(player.getNickname(), 687 - i * 155, 520);
            }
            // Paint dealer
            if (dealerAvatarImage != null) {
                g.drawImage(dealerAvatarImage, 325, 0, 120, 120, this);
            }
            for (int i = 0; i < dealer.getCards().size(); i++) {
                Card card = dealer.getCard(i);
                Image img = getCardImage(card);
                if (i == 0 && !dealer.isShowFirstCard()) {
                    img = cardBackImage;
                }
                if (img != null) {
                    g.drawImage(img, 285 + i * 40, 150, 30, 40, this);
                }
            }
            if (dealer.calPoints(dealer.getCards()) > 21 && bustImage != null) {
                g.drawImage(bustImage, 325, 100, 120, 120, this);
            }
        }
        
        // Draw moving cards
        for (int i = 0; i < 5; i++) {
            if (cards[i] != null && cards[i].isVisible() && cards[i].getImage() != null) {
                g.drawImage(cards[i].getImage(), cards[i].getX(), cards[i].getY(), 30, 40, this);
            }
        }
    }
    
    /**
     * Add an observable to observe
     * @param observable, object to observe
     */
    public void addObservable(Observable observable) {
        this.observable = observable;
        this.observable.addObserver(this);
    }
    
    /**
     * receive data from observable and update
     */
    @Override
    public void update(Observable o, Object arg) {
        Game game = (Game) o;
        this.players = game.getPlayers();
        this.userPlayer = game.getUserPlayer();
        this.allPlayers = game.getAllPlayers();
        this.dealer = game.getDealer();
        this.round = game.getRound();
        this.roundResult = game.getRoundResult();
        this.roundResultSec = game.getRoundResultSec();
        this.chipChanged = game.getChipChanged();
        this.targetChip = game.getTargetChip();
        this.playersRanking = game.getPlayersRanking();
        if (actionPanel.isVisible()) {
            actionPanel.takeData(userPlayer, targetChip, round, controller);
        }
    }
    
    /**
     * Get moving cards
     * @return cards
     */
    public MovingCard[] getCards() {
        return cards;
    }
    
    /**
     * Get target positions
     * @return pos
     */
    public int[][] getPos() {
        return pos;
    }
    
    /**
     * Get messagePanel
     * @return messagePanel
     */
    public MessagePanel getMessagePanel() {
        return messagePanel;
    }
    
    /**
     * Get messagePanel2
     * @return messagePanel2
     */
    public MessagePanel getMessagePanel2() {
        return messagePanel2;
    }
    
    /**
     * Get messagePanel3
     * @return messagePanel3
     */
    public MessagePanel getMessagePanel3() {
        return messagePanel3;
    }
    
    /**
     * Get messagePanel4
     * @return messagePanel4
     */
    public MessagePanel getMessagePanel4() {
        return messagePanel4;
    }
    
    /**
     * Get messagePanel5
     * @return messagePanel5
     */
    public BetPanel getBetPanel() {
        return betPanel;
    }
    
    /**
     * Get insurancePanel
     * @return insurancePanel
     */
    public InsurancePanel getInsurancePanel() {
        return insurancePanel;
    }
    
    /**
     * Get actionPanel
     * @return actionPanel
     */
    public ActionPanel getActionPanel() {
        return actionPanel;
    }
    
    /**
     * Get settlePanel
     * @return settlePanel
     */
    public SettlePanel getSettlePanel() {
        return settlePanel;
    }
    
    /**
     * Set controller
     * @param controller
     */
    public void setController(GameController controller) {
        this.controller = controller;
        actionPanel.setController(controller);
    }
}
