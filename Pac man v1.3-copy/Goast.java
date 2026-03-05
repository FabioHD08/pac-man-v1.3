import greenfoot.*;

public class Goast extends Actor
{
    public void act()
    
    {
        if(wandVorne())
        {
            int zufall = Greenfoot.getRandomNumber(4); // 0–3
            setRotation(zufall * 90); // 0°, 90°, 180°, 270°
        }

        move(5);
        if(getX() == 0 || getY() == 0)
        {
            getWorld().removeObject(this);
            
        }
    }

    private boolean wandVorne()
    {
        int dx = 0;
        int dy = 0;

        if(getRotation() == 0)      dx = 3;   // rechts
        if(getRotation() == 90)     dy = 3;   // unten
        if(getRotation() == 180)    dx = -3;  // links
        if(getRotation() == 270)    dy = -3;  // oben

        return getOneObjectAtOffset(dx, dy, Walls_Gerade.class) != null;
    }

    public Goast()
    {
        getImage().scale(40, 40);
        setRotation(0); // startet nach rechts
    }
}