import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class MainCharacter extends GameObject{
    int x;
    int y;
    boolean collided;
    ArrayList<GameObject> collidedWith;


    public MainCharacter(){
        super(960, 980, 50, 50);
        this.collided = false;
    }



    @Override
    public void draw(Graphics g, MainCharacter mc) {
        int[] relcoords = getRelativeCoordinates(mc);
        g.setColor(Color.blue);
        g.fillRect(700, 500, width, height);
    }

}
