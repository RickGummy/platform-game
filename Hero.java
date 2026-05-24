import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;
/**
 * Write a description of class Hero here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Hero extends AnimatedActor
{
    private boolean isFacingRight;
    private int vSpeed;
    private int acceleration;
    private int jumpHeight; //how high to jump
    
    public static int score = 0;
    public static int level = 1;
    //public static int lives; 
    
    public Hero() {
        super();
        isFacingRight = true;
        vSpeed = 0;
        acceleration = 1;
        jumpHeight = -16;
        //lives = 3; 
    }
    
    /**
     * Act - do whatever the Hero wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        checkKeys();
        checkFalling();
        end();
        dead();
    }
    
    // resets static variables
    public static void reset() {
        score = 0;
        level = 1;
    }
    
    /**
     * checks which keys are down
     */
    private void checkKeys() {
        
        if(Greenfoot.isKeyDown("right")) {
            super.animate(0,2, false);
            // x coordinate is the score
            
        }
        if(Greenfoot.isKeyDown("left")) {
            super.animate(0,2, true);
            // x coordinate is the score
            
        }
        if(Greenfoot.isKeyDown("space") && (onPlatform()) || Greenfoot.isKeyDown("up") && (onPlatform())) {
            // negative numbers mean character goes up
            jumpHeight = -16;
            vSpeed = jumpHeight;
            fall();
        }
        if(Greenfoot.isKeyDown("a") && (onPlatform())) {
            // negative numbers mean character goes up
            jumpHeight = -22;
            vSpeed = jumpHeight;
            fall();
        }
        
        // for testing purposes
        if(Greenfoot.isKeyDown("f")) {
            List<EndPlatform> end = getWorld().getObjects(EndPlatform.class);
            
            
            setLocation(end.get(0).getX(), 0);
            
        }
        
    }
    
    // to see if the actor moved
    public boolean ifMoved() {
        if (this.getX() != Game.spawnCoords[0] || this.getY() != Game.spawnCoords[1]) {
            return true;
        }
        return false;
    }
   
    /**
     * falling
     */
    private void fall() {
        setLocation(getX(), getY() + vSpeed);
        vSpeed = vSpeed + acceleration;
        while(isTouching(Platform.class) || isTouching(EndPlatform.class)) {
            setLocation(getX(), getY() - 1);
        }
        setLocation(getX(), getY() + 1);
    }

    /**
     * detect if hero is on the ground
     */
    private boolean onGround() {
        if (this.getY() >= 600) {
            return true;
        } else {
            return false;
        }
    }
    
    // to see if the actor is falling
    /**
     * fall if not on the ground
     */
    private void checkFalling() {
        if(onGround() == false && !onPlatform()) {
            fall();
        } else if (onPlatform()) {
            ;
        }
    }
    
    /**
     * checks to see if the actor is on the platform
     */
    private boolean onPlatform() {
        if(isTouching(Platform.class)) {
            Actor plat = getOneIntersectingObject(Platform.class);
            //int platx = plat.getX() - plat.getImage().getWidth()/2;
            int platy = plat.getY() - plat.getImage().getHeight()/2;
            
            //int herox = this.getX();
            int heroy = this.getY();
            
            if (heroy > platy) {
                return false;
            } else {
                return true;
            }
        } 
        return false;
    }
    
    // what happens when the actor touches the end platform
    private void end() {
        if(isTouching(EndPlatform.class)) {
            level += 1;
            this.score += EndPlatform.score;
            
            // checks if the hero is on the last level - level 3
            if (level > 3) {
                Greenfoot.setWorld(new DeathScreen());
            } else {
                Greenfoot.setWorld(new Game(level));
            }
        }
    }
    
    /**
     * subtract heart when the actor touches the ground and restart if all three lives are gone
     */
    private void dead() {
        if (onGround()) {
            //lives = lives - 1;
            // removes the heart in the top left corner
            // List <Heart> hearts = getWorld().getObjects(Heart.class);
            // Heart h = hearts.get(hearts.size()-1);
            // getWorld().removeObject(h);
            
            Greenfoot.setWorld(new DeathScreen());
        } 
    }
}
