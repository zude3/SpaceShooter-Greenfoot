import greenfoot.*;

public class ShieldPowerUp extends Actor
{
    private int speed = 3;

    public ShieldPowerUp()
    {
        GreenfootImage img = new GreenfootImage(30, 30);
        img.setColor(new Color(0, 150, 255));
        img.fillOval(0, 0, 30, 30); 
        img.setColor(Color.WHITE);
        img.drawOval(0, 0, 29, 29); 
        setImage("powerupYellow_shield.png");
    }

    public void act()
    {
        setLocation(getX(), getY() + speed);
        checkCollision();
        checkOutOfBounds();
    }
 
    private void checkCollision()
    {
        Player player = (Player) getOneIntersectingObject(Player.class);
 
        if (player != null) {
            
            player.activateShield(); 
            
            getWorld().removeObject(this);
        }
    }
 
    private void checkOutOfBounds()
    {
        if (getWorld() != null && isAtEdge()) {
            getWorld().removeObject(this);
        }
    }
}