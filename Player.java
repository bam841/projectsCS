import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class character here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Player extends Actor {
    private int speed = 5;
    private int jumpStrength = 15;
    private int ySpeed = 0;
    private boolean onGround = false;

    // Fire rate variables
    private int fireRateCooldown = 20;  // Cooldown between shots (in act cycles)
    private int fireRateTimer = 0;      // Timer to track cooldown

    // Constructor for the Player class
    public Player() {
        GreenfootImage image = getImage(); // Get the current image of the player
        image.scale(image.getWidth() / 3, image.getHeight() / 3); // Scale the image to 1/3 of its original size (making the character smaller)
        setImage(image); // Set the scaled image as the player's image
    }

    // The act method is called continuously to update the behavior of the player
    public void act() {
        handleMovement();   // Handle left and right movement of the player
        handleJump();       // Handle the jumping action
        handleShooting();   // Handle shooting action (if applicable)
        applyGravity();     // Apply gravity to the player
        checkGround();      // Check if the player is standing on the ground
    }

    // Handles player movement (left and right)
    private void handleMovement() {
        // Move the player to the left when the left arrow key is pressed
        if (Greenfoot.isKeyDown("left")) {
            setLocation(getX() - speed, getY()); // Move the player left by 'speed' pixels
        }
        // Move the player to the right when the right arrow key is pressed
        if (Greenfoot.isKeyDown("right")) {
            setLocation(getX() + speed, getY()); // Move the player right by 'speed' pixels
        }
    }

    // Handles the jumping action of the player
    private void handleJump() {
        // Allow the player to jump when the up arrow key is pressed, but only if they are on the ground
        if (Greenfoot.isKeyDown("up") && onGround) {
            ySpeed = -jumpStrength; // Set the vertical speed to a negative value to make the player jump up
            onGround = false; // The player is no longer on the ground while in the air
        }
    }

    // Handles shooting functionality with fire rate control
    private void handleShooting() {
        // Fire a bullet only if the cooldown timer is zero and space is pressed
        if (Greenfoot.isKeyDown("space") && fireRateTimer <= 0) {
            Bullet bullet = new Bullet(); // Create a new bullet object
            int bulletOffsetX = 30;  // Adjust for bullet's x-position (shooting slightly to the right of the player)
            int bulletOffsetY = -10; // Adjust for bullet's y-position (adjusting the bullet's shooting height)
            getWorld().addObject(bullet, getX() + bulletOffsetX, getY() + bulletOffsetY); // Add the bullet to the world
            bullet.setRotation(0); // Set the bullet's rotation to 0 (shooting to the right)
            fireRateTimer = fireRateCooldown; // Reset the fire rate timer to enforce cooldown
        }
        
        // Decrease the fire rate timer after each act cycle
        if (fireRateTimer > 0) {
            fireRateTimer--;  // Decrease the timer to count down until the next shot is allowed
        }
    }

    // Applies gravity to the player
    private void applyGravity() {
        ySpeed++; // Gravity effect, increasing the downward speed over time
        setLocation(getX(), getY() + ySpeed); // Move the player down based on the ySpeed
        // Prevent the player from falling below the ground
        if (getY() >= getWorld().getHeight() - 50) {
            setLocation(getX(), getWorld().getHeight() - 50); // Set the player's y position to the ground level
            ySpeed = 0; // Stop the downward movement (reset vertical speed)
        }
    }

    // Checks if the player is standing on the ground
    private void checkGround() {
        // The player is considered "on the ground" if their y-position is at or near the bottom of the world
        onGround = getY() >= getWorld().getHeight() - 200; // Check if the player's y-coordinate is near the ground
    }
}
