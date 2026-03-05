import greenfoot.*;

public class Player extends Actor
{
    private int speed = 3;
    

    public Player()
    {
        getImage().scale(55,55);  
    }

    public void act()
    {
        movePlayer();
       
        if (isTouching(Goast.class)) 
        {
            getWorld().removeObject(this);
            Greenfoot.stop();
        }   
    }

    public void movePlayer()
    {
        int oldX = getX();
        int oldY = getY();

        if (Greenfoot.isKeyDown("d"))
        {
            setLocation(getX() + speed, getY());
            setRotation(0);
        }
        if (Greenfoot.isKeyDown("a"))
        {
            setLocation(getX() - speed, getY());
            setRotation(180);
        }
        if (Greenfoot.isKeyDown("w"))
        {
            setLocation(getX(), getY() - speed);
            setRotation(270);
        }
        if (Greenfoot.isKeyDown("s"))
        {
            setLocation(getX(), getY() + speed);
            setRotation(90);
        }

        // 🔴 Wenn Wand berührt → zurücksetzen
        if (isTouching(Walls_Gerade.class))
        {
            setLocation(oldX, oldY);
        }
    }
}