import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class bullet here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */


import greenfoot.*;

public class Bullet extends Actor {
    private int speed = 10;
    
    public Bullet() {
        resizeBullet();
        setRotation(0); // Make sure bullet travels horizontally to the right
    }
    
    // Resizes the bullet
    private void resizeBullet() {
        GreenfootImage image = getImage();
        image.scale(image.getWidth() / 50, image.getHeight() / 50); // Adjust bullet size (1/90 scale)
        setImage(image);
    }
    
    public void act() {
        move(speed); // Move the bullet in the current direction
        
        // Check for collision with Enemy
        Actor enemy = getOneIntersectingObject(Enemy.class);
        if (enemy != null) {
            World world = getWorld();
            if (world != null) {
                world.removeObject(enemy); // Remove the enemy if hit
                world.removeObject(this);  // Remove the bullet
            }
            return;
        }
        
        // Remove bullet when it goes off-screen
        if (isAtEdge()) {
            getWorld().removeObject(this);
        }
    }
}



