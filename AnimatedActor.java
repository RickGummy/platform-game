import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class AnimatedActor here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class AnimatedActor extends Actor
{
    private int frame;  //current frame
    private String name;    //baes name for image
    private String extension;   //file extension
    private int speed;  //speed of animation
    private int speedCounter;   //time to next image change

    public AnimatedActor() {
        frame = 0;
        name = "Hero";
        extension = ".png";
        speed = 3;
        speedCounter = 0;
    }

    public void animate(int first, int last, boolean left) {  //first frame e.g. 0, last frame e.g. 3
        if(speedCounter >= speed) { //Only animate when counter has reached speed
            speedCounter = 0;   //reset counter
            if(frame < first || frame >= last) {    //if the frame is outside the first/last range
                frame = first;    //set to first frame
            }
            else {
                frame++;    //otherwise add 1 to the frame number
            }
            setImage(name+frame+extension); //display the next image
            if(left) {
                mirrorImage();
                

            }
        }
        else { 
            speedCounter++; //if counter not up to speed add 1 to counter
        }
    }
    
    private void mirrorImage() {
        GreenfootImage img = getImage();
        img.mirrorHorizontally();
        setImage(img);
    }

}
