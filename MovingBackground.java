import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MovingBackground here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MovingBackground extends Mover
{
    private GreenfootImage background;
     
    public MovingBackground(double project1, double project2) {
        super(3);
        background = getImage();
        background.scale((int)(background.getWidth() * project1), (int)(background.getHeight() *  project2));
    }
    
    /**
     * Act - do whatever the MovingBackground wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        // Add your action code here.
        move();
    }
    
    public int getHeight(){
        return background.getHeight();
    }
}
