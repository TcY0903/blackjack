package com.github.tcy0903.model.characters;

import java.util.Random;

/**
 * Player acts according to pre-set instructions
 */
public class AIPlayer extends Player {
    private int betBound;           // How many chip bet
    private boolean buyInsurance;   // Player will buy insurance or not
    private int hitBound;           // Hit while points < hitBound
    private int splitBound;         // Split while points < splitBound
    private int doubleUpperBound;   // Upper bound of double down
    private int doubleLowerBound;   // Lower bound of double down

    /**
     * Constructor of AIPlayer
     * @param nickname
     * @param chip
     */
    public AIPlayer(String nickname, int chip) {
        super(null, nickname, chip);
        Random r = new Random();
        // Fixed: correct resource path without "resources/" prefix
        int avatarNum = r.nextInt(9) + 1;  // Returns 1-9
        this.avatarPath = String.format("img/Avatars/avatar%d.png", avatarNum);
        
        int type = r.nextInt(4);  // Should be 4 to include type 3 (0,1,2,3)
        if(type == 0) {
            betBound = 50;
            buyInsurance = r.nextBoolean();         // Random
            hitBound = 16;                          // hit until has 16
            splitBound = 12;                        // split if under 12
            doubleUpperBound = 11;                  // double down when has 11
            doubleLowerBound = 11;
        } else if(type == 1) {
            betBound = 50;
            buyInsurance = false;                   // Don't take insurance
            hitBound = 16;                          // hit until has 16
            splitBound = 12;                        // split if under 12
            doubleUpperBound = 11;                  // double down when has 11
            doubleLowerBound = 11;
        } else if(type == 2) {
            betBound = 100;
            buyInsurance = false;                   // Don't take insurance
            hitBound = 16;                          // hit until has 16
            splitBound = 14;                        // split if under 14
            doubleUpperBound = 11;                  // double down when has 11
            doubleLowerBound = 10;
        } else {
            betBound = 150;
            buyInsurance = r.nextBoolean();         // Random
            hitBound = 17;                          // hit until has 17
            splitBound = 14;                        // split if under 14
            doubleUpperBound = 11;                  // double down when has 10-12
            doubleLowerBound = 9;
        }
    }

    // Getters...
    public int getBetBound() {
        return betBound;
    }
    
    public boolean buyInsurance() {
        return buyInsurance;
    }
    
    public int getHitBound() {
        return hitBound;
    }
    
    public int getSplitBound() {
        return splitBound;
    }
    
    public int getDoubleUpperBound() {
        return doubleUpperBound;
    }
    
    public int getDoubleLowerBound() {
        return doubleLowerBound;
    }
}