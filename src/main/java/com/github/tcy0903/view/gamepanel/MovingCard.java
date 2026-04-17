package com.github.tcy0903.view.gamepanel;

import java.awt.Image;

import javax.swing.ImageIcon;

/**
 * Moving card using for animation
 */
import java.net.URL;

public class MovingCard {
    private Image img;          // Image of card
    private int x;              // Coordinate x
    private int y;              // Coordinate y
    private int tarX;           // Target x
    private int tarY;           // Target y
    private int direction;      // Move direction
    private boolean isVisible;  // If card is visible
    
    /**
     * Constructor of MovingCard
     * @param resourcePath, path to image resource
     * @param x,            initial x coordinate
     * @param y,            initial y coordinate
     * @param tarX,         target x coordinate
     * @param tarY,         target y coordinate
     * @param direction,    direction that card moves
     */
    public MovingCard(String resourcePath, int x, int y, int tarX, int tarY, int direction) {
        // Load image from classpath resources
        URL imageUrl = MovingCard.class.getClassLoader().getResource(resourcePath);
        if (imageUrl != null) {
            this.img = new ImageIcon(imageUrl).getImage();
        } else {
            System.err.println("Image not found: " + resourcePath);
            this.img = null;  // Will be handled by caller
        }
        
        this.x = x;
        this.y = y;
        this.tarX = tarX;
        this.tarY = tarY;
        this.direction = direction;
        this.isVisible = false;  // Default not visible
    }
    
    /**
     * Alternative constructor that accepts Image directly
     * @param img, Image object
     * @param x, initial x coordinate
     * @param y, initial y coordinate
     * @param tarX, target x coordinate
     * @param tarY, target y coordinate
     * @param direction, direction that card moves
     */
    public MovingCard(Image img, int x, int y, int tarX, int tarY, int direction) {
        this.img = img;
        this.x = x;
        this.y = y;
        this.tarX = tarX;
        this.tarY = tarY;
        this.direction = direction;
        this.isVisible = false;
    }
    
    /**
     * card moves to target point
     */
    public void move() {
        if(direction == 0) {
            if(x < tarX)  x += 10; 
            if(y < tarY)  y += 2;
        } else if(direction == 1) {
            if(x < tarX)  x += 5;
            if(y < tarY)  y += 4;
        } else if(direction == 2) {
            if(y < tarY)  y += 10;
        } else if(direction == 3) {
            if(x > tarX)  x -= 5;
            if(y < tarY)  y += 4;
        } else {
            if(x > tarX)  x -= 10;
            if(y < tarY)  y += 2;
        }
    }
    
    /**
     * Check if card has reached target position
     * @return true if card is at target position
     */
    public boolean hasReachedTarget() {
        switch(direction) {
            case 0: return x >= tarX && y >= tarY;
            case 1: return x >= tarX && y >= tarY;
            case 2: return y >= tarY;
            case 3: return x <= tarX && y >= tarY;
            case 4: return x <= tarX && y >= tarY;
            default: return true;
        }
    }
    
    // Getters and Setters
    public Image getImage() {
        return img;
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public boolean isVisible() {
        return isVisible;
    }
    
    public void setImage(Image img) {
        this.img = img;
    }
    
    public void setIsVisible(boolean isVisible) {
        this.isVisible = isVisible;
    }
    
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void setTarget(int tarX, int tarY) {
        this.tarX = tarX;
        this.tarY = tarY;
    }
}
