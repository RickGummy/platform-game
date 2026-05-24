import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Menu here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Menu extends World
{
    World prevWorld;
    
    
    GreenfootImage background = getBackground();
    Color outline = new Color (255,250,250);
    Color box = new Color (105,105,105);
    Color font = new Color (255,250,250);
    
    // this is to compensate for the new project's dimension.
    // i did this cause i was lazy and didn't want to make a general formula
    int addw = 100;
    int addv = 50;
    
    /**
     * Constructor for objects of class Menu.
     * 
     */
    public Menu(World title)
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 600, 1); 
        
    
        
        background.setColor(outline);
        background.drawRect(150 + addw, 150 + addv, 300, 200);
        background.setColor(box);
        background.drawRect(175 + addw, 187 + addv, 250, 50);
        background.drawRect(175 + addw, 262 + addv, 250, 50);
        showText("CONTINUE", 300 + addw, 217 + addv);
        showText("END", 300 + addw, 290 + addv);
        
        prevWorld = title;
        
        
    }
    
    
    public void act()
    {
        contPrevWorld();
        goToLeaderBoard();
    }
    
    /**
     * contPrevWorld - resumes to the previous world
     */
    private void contPrevWorld()
    {
        MouseInfo mouse = Greenfoot.getMouseInfo();
        
        if (mouse != null && 175 + addw < mouse.getX() && mouse.getX() < 425 + addw && 187 + addv < mouse.getY() && mouse.getY() < 237 + addv && mouse.getButton() == 1)
        {
            Greenfoot.setWorld(prevWorld);
        }
    }
    
    /**
     * goToLeaderBoard - go to leaderboards when pressed on end button
     */
    private void goToLeaderBoard()
    {
        MouseInfo mouse = Greenfoot.getMouseInfo();
        
        if (mouse != null && 175 + addw < mouse.getX() && mouse.getX() < 425 + addw && 262 + addv < mouse.getY() && mouse.getY() < 312 + addv && mouse.getButton() == 1)
        {
            Greenfoot.setWorld(new LeaderBoard());
        }
    }
}
