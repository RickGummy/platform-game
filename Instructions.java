import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Instructions here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Instructions extends World
{
    
    
    
    GreenfootImage background = getBackground();
    Color outline = new Color (255,250,250);
    Color box = new Color (105,105,105);
    Color font = new Color (255,250,250);
    
    // this is to compensate for the new project's dimension.
    // i did this cause i was lazy and didn't want to make a general formula
    int addw = 100;
    int addv = 50;
    
    /**
     * Constructor for objects of class Instructions.
     * 
     */
    public Instructions()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 600, 1); 
        
    
        
        //title
        showText("SIDE SCROLLER", 300 + addw, 50 + addv);
        //instructions
        showText("This computer game is called Side Scroller. The goal of the game ", 300 + addw, 100 + addv);
        showText("is to reach the end platform in each level. ", 300 + addw, 125 + addv);
        showText("There are 3 levels.", 300 + addw, 150 + addv);
        showText("The controls of the game are:", 300 + addw, 200 + addv);
        showText("Space: to jump", 300 + addw, 225 + addv);
        showText("Up arrow: to jump", 300 + addw, 250 + addv);
        showText("Left arrow: go back", 300 + addw, 275 + addv);
        showText("Right arrow: go forward", 300 + addw, 300 + addv);
        
        
        // BACK button
        background.setColor(outline);
        background.drawRect(250 +addw, 400 + addv, 100, 25);
        showText("BACK", 300 + addw, 412 + addv);
        
    }
    
    public void act()
    {
        backButton();
        esc();
    }
    
    /**
     * backButton - this activates the back button
     */
    private void backButton()
    {
        MouseInfo mouse = Greenfoot.getMouseInfo();

        if (mouse != null && 250 + addw <= mouse.getX() && mouse.getX() <= 350 + addw && 400 + addv <= mouse.getY() && mouse.getY() <= 425 + addv && mouse.getButton() == 1 )
        {
            Greenfoot.setWorld(new TitleScreen());
        }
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
    
}
