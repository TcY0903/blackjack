package com.github.tcy0903.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

import javax.sound.sampled.*;
import javax.swing.Timer;

public class SoundManager {
    private static SoundManager instance;
    private Clip bgmClip;       // Background music clip
    private String currentBGM;  // Track currently playing BGM path

    private SoundManager() {}

    public static SoundManager getInstance() {
        if (instance == null) {
            instance = new SoundManager();
        }
        return instance;
    }

    /**
     * Play background music (stops any currently playing BGM first)
     * @param resourcePath path to audio file (e.g., "audio/bgm.wav")
     */
    public void playBGM(String resourcePath) {
        // Stop current BGM if playing
        stopBGM();
        
        try {
            URL soundUrl = getClass().getClassLoader().getResource(resourcePath);
            if (soundUrl == null) {
                System.err.println("BGM not found: " + resourcePath);
                return;
            }
            
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundUrl);
            bgmClip = AudioSystem.getClip();
            bgmClip.open(audioIn);
            bgmClip.start();
            currentBGM = resourcePath;
            
            bgmClip.loop(Clip.LOOP_CONTINUOUSLY);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Stop currently playing background music
     */
    public void stopBGM() {
        if (bgmClip != null && bgmClip.isRunning()) {
            bgmClip.stop();
            bgmClip.close();
            bgmClip = null;
            currentBGM = null;
        }
    }

    /**
     * Play short sound effect (auto-closes when finished)
     * @param resourcePath path to audio file (e.g., "audio/press.wav")
     */
    public void playSound(String resourcePath) {
        try {
            URL soundUrl = getClass().getClassLoader().getResource(resourcePath);
            if (soundUrl == null) {
                System.err.println("Sound not found: " + resourcePath);
                return;
            }
            
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundUrl);
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            
            // Auto-close clip when playback finishes
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            });
            
            clip.start();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Play sound effect after a delay
     * @param resourcePath path to audio file
     * @param delayMs delay in milliseconds before playing
     */
    public void delayPlay(String resourcePath, int delayMs) {
        Timer timer = new Timer(delayMs, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                playSound(resourcePath);
                ((Timer) e.getSource()).stop();
            }
        });
        timer.setRepeats(false);  // Only fire once
        timer.start();
    }

    /**
     * Play a sound effect multiple times with delays between each play
     * @param resourcePath path to audio file
     * @param times number of times to play
     * @param delayMs delay in milliseconds between plays
     */
    public void playSoundRepeating(String resourcePath, int times, int delayMs) {
        if (times <= 0) return;
        
        Timer timer = new Timer(delayMs, null);
        timer.addActionListener(new ActionListener() {
            int played = 0;
            
            @Override
            public void actionPerformed(ActionEvent e) {
                playSound(resourcePath);
                played++;
                
                if (played >= times) {
                    timer.stop();
                }
            }
        });
        timer.start();
    }
}
