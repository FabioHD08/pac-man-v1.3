import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Coins here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Coins extends Actor

{
    public static int counter =0;

    /**
     * Act - do whatever the Coins wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        
        if(isTouching(Player.class))
        {
            getWorld().removeObject(this);
            counter = counter+1;
        }
        
        if(counter > 45)
        {
            Greenfoot.stop();
        }
      }
}
