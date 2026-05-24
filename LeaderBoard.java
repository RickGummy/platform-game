import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;

/**
 * Write a description of class LeaderBoard here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class LeaderBoard extends World
{
    GreenfootImage background = getBackground();

    Color outline = new Color (255,250,250);
    Color box = new Color (105,105,105);
    Color font = new Color (255,250,250);

    static String[] players = new String[10];
    static int[] scores = {0,0,0,0,0,0,0,0,0,0};

    private int highScore = 0;
    String playerName = Game.pName;
    int score = Hero.score + EndPlatform.score;
    int oneRun = 0;
    int smallest = 0;
    int index = 0;
    
    // this is to compensate for the new project's dimension.
    // i did this cause i was lazy and didn't want to make a general formula
    int addw = 100;
    int addv = 50;

    /**
     * Constructor for objects of class LeaderBoard.
     * 
     */
    public LeaderBoard()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 600, 1); 
    

        //leaderboard
        background.setColor(outline);
        background.drawRect(25+addw, 25+addv, 550, 400);
        background.setColor(box);
        for(int i = 0; i < 9; i++)
        {
            background.drawLine(25+addw, 65 + 40*i + addv, 575 + addw, 65 + 40*i + addv); 

        }
        background.drawLine(500 + addw, 25 + addv, 500 + addw, 425 + addv);

        //button for new game
        background.setColor(outline);
        background.drawRect(200 + addw, 435 + addv, 200, 50);
        showText("NEW GAME", 300 + addw, 460 + addv);


    }

    public void act()
    {
        addPlayer();
        displayBoard();
        newGame();

    }

    /**
     * resetScores - resets the scores and players array
     */
    private void reset()
    {
        for (int i = 0; i < 10; i++)
        {
            scores[i] = 0;
            players[i] = null;

        }
    }

    /**
     * newGame - this creates a new game of asteroids
     */
    private void newGame()
    {
        MouseInfo mouse = Greenfoot.getMouseInfo();

        if (mouse != null && 200 + addw <= mouse.getX() && mouse.getX() <= 400 + addw && 435 + addv <= mouse.getY() && mouse.getY() <= 485 + addv && mouse.getButton() == 1 )
        {
            Greenfoot.setWorld(new TitleScreen());
        }

    }

    /**
     * addPlayer - this checks and adds a new player to the leaderboard
     */
    private void addPlayer()
    {
        // // find smallest number in scores
        // for (int i = 0; i < 10; i++)
        // {
        // if (scores[i] < smallest)
        // {
        // smallest = scores[i];
        // index = i;
        // }

        // }

        for (int i = 0; i < scores.length; i++)
        {
            if (score > scores[i] && oneRun == 0)
            {
                // shifting
                // while (i < 9 && scores[i+1] != scores[i])
                // {
                    // scores[i+1] = scores[i];
                    // players[i+1] = players[i];
                    // i+=2;

                    

                // }
                
                int shift = 9-i;
                for (int a=0; a < shift; a++)
                {
                    scores[9-a] = scores[8-a];
                    players[9-a] = players[8-a];
                    
                }
                
                
                scores[i] = score;
                players[i] = playerName;

                
                oneRun++;
            }
        }
    }
    
    /**
     * displayBoard - displays the leaderBoard stats
     */
    private void displayBoard()
    {
        // enters the name in scoreboard
        for (int n = 0; n< 10; n++)
        {
            background.setColor(font);
            showText(players[n], 525/2 + addw, 10 + 40 * (n+1) + addv);
            showText(""+ scores[n], 530 + addw, 10+ 40*(n+1) + addv);
        }
    }
}
