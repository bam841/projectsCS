import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class bg here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */


import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class bg here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class bg extends World {
    private int spawnRate = 100;  // Interval for enemy spawning (adjust to your liking)
    private int spawnTimer = 0;   // Timer for controlling spawn rate

    public bg() {
        // Set the world size to fit the background
        super(1000, 600, 1, 1920, 600);  // Reduced height for better display compatibility

        // Set background image to match the dimensions
        GreenfootImage bg = new GreenfootImage("MetalSlug2-Mission1.jpg");
        bg.scale(1920, 600);  // Resize background
        setBackground(bg);

        // Create and add the player at the ground level
        Player player = new Player();
        addObject(player, 100, getHeight() - 50);  // Position player at ground level
            
        prepare();
    }

    public void act() {
        spawnEnemies();  // Call the method to spawn enemies at intervals
    }
    
    // Method to handle enemy spawning
    private void spawnEnemies() {
        spawnTimer++;  // Increment the timer

        if (spawnTimer >= spawnRate) {  // Check if it's time to spawn an enemy
            int spawnX = getWidth();  // Spawn the enemy off-screen on the right
            int spawnY = Greenfoot.getRandomNumber(getHeight() - 100);  // Random Y position (keep it within the screen height range)
            
            Enemy enemy = new Enemy();  // Create a new enemy
            addObject(enemy, spawnX, spawnY);  // Add the enemy at the spawn location

            spawnTimer = 0;  // Reset the timer
        }
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare() {
        // No need to add sample enemies manually here anymore; the spawn function handles it
    }
}
