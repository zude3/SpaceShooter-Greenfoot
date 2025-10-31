import greenfoot.*;

public class ShipSelector extends Actor
{
    private String shipPrefix;
    private GreenfootImage selectedImage;
    private GreenfootImage normalImage;
    private boolean isSelected = false;

    public ShipSelector(String prefix, String displayImageName)
    {
        this.shipPrefix = prefix;
        this.normalImage = new GreenfootImage(displayImageName);
        this.selectedImage = new GreenfootImage(displayImageName);
        this.selectedImage.setColor(Color.ORANGE);
        this.selectedImage.drawRect(0, 0, selectedImage.getWidth()-1, selectedImage.getHeight()-1);
        
        if (SpaceWorld.shipPrefix.equals(this.shipPrefix)) {
            isSelected = true;
            setImage(selectedImage);
        } else {
            setImage(normalImage);
        }
    }
    
    public void act()
    {
        if (Greenfoot.mouseClicked(this))
        {
            SpaceWorld.shipPrefix = this.shipPrefix;
            
            for (ShipSelector selector : getWorld().getObjects(ShipSelector.class)) {
                selector.deselect();
            }
            
            this.select();
        }
    }
    
    public void select() {
        isSelected = true;
        setImage(selectedImage);
    }
    
    public void deselect() {
        isSelected = false;
        setImage(normalImage);
    }
}