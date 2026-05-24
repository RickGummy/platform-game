import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Game extends World
{
    // image is royalty free
    GreenfootImage background = getBackground();
    public static String pName;
    
    private int height;


    // where the actor spawns
    public static int[] spawnCoords = {60, 230};
    
    private static int maxDistance = 430;
    
    // this is to compensate for the new project's dimension.
    // i did this cause i was lazy and didn't want to make a general formula
    int addw = 100;
    int addv = 50;

    private long time30;
    private long interval = 30000;
    
    // set the timer one time
    private boolean once = true; 
    
    public Game(int level) {
        super(800, 600, 1, false);
        
        for (int i = 0; i < 50; i++) {
            MovingBackground back = new MovingBackground(1, 1);
            
            addObject(back, back.getImage().getWidth() * i, getHeight()-100);
        }
        
        
        
        if (level == 1) {
            this.pName = Greenfoot.ask("Write your player name: ");
            firstLevel();
                //secondLevel();
            //thirdLevel();
        }
        if (level == 2) {
            secondLevel();
        }
        if (level == 3) {
            thirdLevel(); 
        }
    }
    
    // main method
    public void act() {
        esc();
        info();
        timer();
    }
    
    // timer for 30 seconds
    private void timer() {
        List<Hero> hero = getObjects(Hero.class);
        
        if (hero.get(0).ifMoved() && once) {
            time30 = System.currentTimeMillis() + interval; 
            once = false; 
        }
        
        if (System.currentTimeMillis() > time30 && time30 != 0) {
            Greenfoot.setWorld(new DeathScreen());
        }
    }
    
    // displays player info such as level counter and score
    private void info() {
        // level
        this.showText("Level: " + Hero.level, getWidth() - 75, 25);
        // score
        int score = Hero.score + EndPlatform.score;
        this.showText("Score: " + score, 75, 25);
        // time
        if (time30 - System.currentTimeMillis() > 0) {
            this.showText("" + (int)((time30 - System.currentTimeMillis()) * 0.001), getWidth()/2, 25);
        }
                
    }
    
    private void firstLevel() {        
        int[] platformHeights = new int[30];
        platformHeights[0] = 300;
        
        int lowerBound = 500;
        int upperBound = 100;
        
        addObject(new Platform(), 60, platformHeights[0]);
        
        // minus 1 to account for end platform
        
        for (int i = 1; i < platformHeights.length; i++) {
            // gets a random height between a specified range -100 , 100
            int height = Greenfoot.getRandomNumber(200) - 100;
            platformHeights[i] = platformHeights[i-1] + height;
            // prevent this from being negative or below the screen
            while ( platformHeights[i] <= upperBound || platformHeights[i] >= lowerBound) {
                int pos = Greenfoot.getRandomNumber(200);
                
                if (platformHeights[i] <= upperBound) {
                    platformHeights[i] += pos;
                }
                if (platformHeights[i] >= lowerBound) {
                    platformHeights[i] -= pos; 
                }
            }
    
            
            addObject(new Platform(), 100 * i * 2 + 50, platformHeights[i]);
            
            // code for adding the end platform
            if (i == platformHeights.length - 1) {
                addObject(new EndPlatform(200 * (i+1) + 50), 200 * (i+1) + 50, platformHeights[i]);
            }
        }
        
        // places the hero
        Hero hero = new Hero();
        addObject (hero, spawnCoords[0], spawnCoords[1]);
    }

    
    public void secondLevel() {
        int[] platformHeights = new int[30];
        platformHeights[0] = 300;
        
        int lowerBound = 500;
        int upperBound = 100;
        int distance = 250;
        
        addObject(new Platform(), 60, platformHeights[0]);
        
        // minus 1 to account for end platform
        
        for (int i = 1; i < platformHeights.length; i++) {
            // gets a random height between a specified range -100 , 100
            int height = Greenfoot.getRandomNumber(300) - 150;
            platformHeights[i] = platformHeights[i-1] + height;
            // prevent this from being negative or below the screen
            while ( platformHeights[i] <= upperBound || platformHeights[i] >= lowerBound) {
                int pos = Greenfoot.getRandomNumber(150);
                
                if (platformHeights[i] <= upperBound) {
                    platformHeights[i] += pos;
                }
                if (platformHeights[i] >= lowerBound) {
                    platformHeights[i] -= pos; 
                }
            }
    
            
            addObject(new Platform(), distance * i + 50, platformHeights[i]);
            
            // code for adding the end platform
            if (i == platformHeights.length - 1) {
                addObject(new EndPlatform(distance * (i+1) + 50), distance * (i+1) + 50, platformHeights[i]);
            }
            
        }
        
        // places the hero
        Hero hero = new Hero();
        addObject (hero, spawnCoords[0], spawnCoords[1]);
        
        
    }
    
    public void thirdLevel() {
        int[] platformHeights = new int[15];
        platformHeights[0] = 300;
        
        int lowerBound = 500;
        int upperBound = 100;
        int distance = 375;
        
        addObject(new Platform(), 60, platformHeights[0]);
        
        // minus 1 to account for end platform
        
        for (int i = 1; i < platformHeights.length; i++) {
            addObject(new Platform(), distance * i + 50, 300);
            
            // code for adding the end platform
            if (i == platformHeights.length - 1) {
                addObject(new EndPlatform(distance * (i+1) + 50), distance * (i+1) + 50, 300);
            }
        }
    
        
        // places the hero
        Hero hero = new Hero();
        addObject (hero, spawnCoords[0], spawnCoords[1]);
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
    
    
    
    public void keepMoving() {
        List <Mover> movers = getObjects(Mover.class);
        List <Platform> platforms = getObjects(Platform.class);
        boolean isGood = false;
        while(! isGood) {
            for(Platform p: platforms) {
                int w = p.getImage().getWidth();
                int le = p.getX() - w/2;
                int ri = p.getX() + w/2;
                if(le <= 60 && ri >= 60) {
                    isGood = true;
                }
            }
            
            if(! isGood) {
                for(Mover m: movers) {
                    m.setLocation(m.getX() - 1, m.getY());
                    }
                }
            }
        }
    
    
    
}
