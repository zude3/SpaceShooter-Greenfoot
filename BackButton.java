import greenfoot.*;

public class BackButton extends Actor
{
    private GreenfootImage imageUp;
    private GreenfootImage imageDown;
    private boolean isVisuallyPressed = false;

    public BackButton()
    {
        imageUp = new GreenfootImage("Backward_BTN.png");
        
        imageDown = new GreenfootImage(imageUp);
        int newWidth = (int)(imageDown.getWidth() * 0.9);
        int newHeight = (int)(imageDown.getHeight() * 0.9);
        imageDown.scale(newWidth, newHeight);
        
        setImage(imageUp);
    }
    
    public void act()
    {
        if (Greenfoot.mousePressed(this))
        {
            if (!isVisuallyPressed)
            {
                setImage(imageDown);
                isVisuallyPressed = true;
            }
        }
        else if (Greenfoot.mouseDragEnded(null) || Greenfoot.mouseClicked(null))
        {
            if (isVisuallyPressed)
            {
                setImage(imageUp);
                isVisuallyPressed = false;
            }
        }

        if (Greenfoot.mouseClicked(this))
        {

            Greenfoot.setWorld(new MainMenu());
        }
    }
}