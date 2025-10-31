import greenfoot.*;
import java.util.ArrayList;

public class ShieldVisual extends Actor
{
    private ArrayList<GreenfootImage> frames;
    private int currentFrame = 0;
    private int animationDelay = 3;
    private int delayCounter = 0;

    public ShieldVisual()
    {
        frames = new ArrayList<>();
        
        
        int totalFrames = 9; 
        
        for (int i = 1; i < totalFrames; i++) {
            frames.add(new GreenfootImage("Nairan - Dreadnought - Shield" + i + ".png"));
        }
  
        if (!frames.isEmpty()) {
            setImage(frames.get(0));
        }
    }

    public void act()
    {
        delayCounter++;
        if (delayCounter >= animationDelay) {
            delayCounter = 0;
            animate();
        }
    }
   
    private void animate()
    {
        setImage(frames.get(currentFrame));
        
        currentFrame = (currentFrame + 1) % frames.size();
    }
}