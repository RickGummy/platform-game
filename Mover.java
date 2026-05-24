import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Mover here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Mover extends Actor
{
    private int speed;  //variable to control movement speed
    
    public Mover() {
        speed = 7;
    }
    
    public Mover(int anySpeed) {
        speed = anySpeed;
    }
    
    /**
     * Act - do whatever the Mover wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void move()
    {
        checkKeys();
    }
    
    /**
     * reset the position according to whether the left or right arrow keys are pressed
     */
    private void checkKeys() {
        // moves the objects left or right while the actor stays in the same place
        if(Greenfoot.isKeyDown("right")) {
            setLocation(getX() - speed, getY());
        }
        
        if(Greenfoot.isKeyDown("left")) {
            setLocation(getX() + speed, getY());
        }
        
    }
}
