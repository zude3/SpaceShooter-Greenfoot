import greenfoot.*;

import java.util.ArrayList;

public class BlueExplosions extends Actor
{
    private ArrayList<GreenfootImage> frames; 
    private int currentFrame = 0;
    private int animationDelay = 3;
    private int delayCounter = 0;
    
    public BlueExplosions()
    {
        frames = new ArrayList<>();
        
        for (int i = 1; i < 11; i++) {
            frames.add(new GreenfootImage("Nuclear_explosion" + i + ".png")); 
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
    
    /**
     * Memainkan animasi ledakan
     */
    private void animate()
    {
        if (currentFrame < frames.size()) {
            setImage(frames.get(currentFrame));
            currentFrame++;
        } else {
            if (getWorld() != null) {
                getWorld().removeObject(this);
            }
        }
    }
}