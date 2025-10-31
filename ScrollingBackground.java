import greenfoot.*;

public class ScrollingBackground extends Actor
{
    private GreenfootImage image;
    private int yOffset = 0;
    private int speed = 1;
    
    private int scaledHeight; 

    public ScrollingBackground(String fileName)
    {
        image = new GreenfootImage(fileName);

    }

    protected void addedToWorld(World world)
    {
        int worldWidth = world.getWidth();
        int worldHeight = world.getHeight();
   
        image.scale(worldWidth, worldHeight);

        scaledHeight = image.getHeight();

        setImage(new GreenfootImage(1, 1));
    }

    public void act()
    {
        if (getWorld() == null) return; 
    
        yOffset += speed;
 
        if (yOffset >= scaledHeight) {
            yOffset = 0;
        }
        
        drawScrollingBackground();
    }

    private void drawScrollingBackground()
    {
        GreenfootImage bg = new GreenfootImage(getWorld().getWidth(), getWorld().getHeight());
   
        bg.drawImage(image, 0, yOffset);
        
        bg.drawImage(image, 0, yOffset - scaledHeight);

        getWorld().setBackground(bg);
    }
}