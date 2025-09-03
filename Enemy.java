import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class enemy here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
import greenfoot.*;

import greenfoot.*;

public class Enemy extends Actor {
    private int speed = 1;

    public void act() {
        if (getWorld() != null) { // Ensure the actor is still in the world
            move(-speed);
            
            // Check for bullet collision and remove both objects safely
            if (isTouching(Bullet.class)) {
                removeTouching(Bullet.class);
                if (getWorld() != null) { // Double check before removing
                    getWorld().removeObject(this);
                }
            }
        }
    }
}
