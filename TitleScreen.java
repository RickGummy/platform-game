import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class TitleScreen here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class TitleScreen extends World
{

    GreenfootImage background = getBackground();
    
   

    Color outline = new Color (255,250,250);
    Color box = new Color (105,105,105);
    Color font = new Color (255,250,250);

    public TitleScreen()
    {    
        // Create a new world with 600x300 cells with a cell size of 1x1 pixels.
        super(800, 600, 1); 
        
        


        //play + quit

        background.setColor(outline);
        int width = 100;
        int height = 25;

        background.drawRect(100, 400, width, height);
        background.drawRect(getWidth() - 200, 400, width, height);
        showText("PLAY", 150, 412);
        showText("QUIT", getWidth() - 150, 412);

        // instructions
        background.drawRect(300, 375, 200, 25);
        showText("INSTRUCTIONS", getWidth()/2 , getHeight()/2 + 87);
        
        
    }

    public void act()
    {
        esc();
        playQuit();
        instructions();
        // whenever the screen gets to the titlescreen, it resets the static variables for actor
        Hero.reset();
    }

    /**
     * esc - stops the scenario
     */
    private void esc() 
    {
        if (Greenfoot.isKeyDown("escape"))
        {
            Greenfoot.setWorld(new Menu(this));

        }
    }

    /**
     * playQuit - this activates the play and quit buttons
     */
    private void playQuit()
    {
        MouseInfo mouse = Greenfoot.getMouseInfo();

        if (mouse != null && 100 <= mouse.getX() && mouse.getX() <= 200 && 400 <= mouse.getY() && mouse.getY() <= 425 && mouse.getButton() == 1 )
        {
            Greenfoot.setWorld(new Game(1));
        }

        if (mouse != null && 600 <= mouse.getX() && mouse.getX() <= 700 && 400 <= mouse.getY() && mouse.getY() <= 425 && mouse.getButton() == 1 )
        {
            Greenfoot.setWorld(new LeaderBoard());
        }

    }

    /**
     * instructions - this activates the instructions button
     */
    private void instructions()
    {
        MouseInfo mouse = Greenfoot.getMouseInfo();

        if (mouse != null && 300 <= mouse.getX() && mouse.getX() <= 500 && 375 <= mouse.getY() && mouse.getY() <= 400 && mouse.getButton() == 1 )
        {
            Greenfoot.setWorld(new Instructions());
        }
    }

}
