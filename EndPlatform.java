import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;
/**
 * Write a description of class EndPlatform here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class EndPlatform extends Mover
{
    private GreenfootImage platform;
    
    // starting point
    private int x;
    
    public static int score;
    
    
    public EndPlatform(int x) {
        platform = getImage();
        platform.scale(platform.getWidth() * 10/150, platform.getHeight() * 10/150);
        
        this.x = x;
        this.score = 0;
    }
    
    /**
     * Act - do whatever the EndPlatform wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        // Add your action code here.
        move();
        heroScore();
    }
    
    private void heroScore() {
        List <Hero> hero = getWorld().getObjects(Hero.class);
        if (hero != null) {
            this.score = this.x - (this.getX());
        }
        
    }
}
