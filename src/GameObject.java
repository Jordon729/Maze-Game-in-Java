import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;
import java.util.ArrayList;


public class GameObject {
    int x;
    int y;
    int width;
    int height;
    boolean collided;
    ArrayList<GameObject> collidedWith;

    public GameObject(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void tick(ArrayList<GameObject> objects){
        this.checkCollision(objects);

    }

    public void draw(Graphics g, MainCharacter mc) {
        handleCollisions();
        int[] relcoords = getRelativeCoordinates(mc);
        g.setColor(Color.red);
        g.fillRect(relcoords[0] + 600, relcoords[1] + 250, width, height);
    }

    public int[] getRelativeCoordinates(MainCharacter mc) {
        int[] ans = new int[2];
        ans[0] = mc.x - this.x;
        ans[1] = mc.y - this.y;
        return ans;
    }

    public void checkCollision(ArrayList<GameObject> objects) {
        int top = y;
        int bottom = y + height;
        int left = x;
        int right = x + width;
        for (GameObject o : objects) {
            if (o == this) {
                continue;
            }
            boolean tempCollided = o.collidesWith(top, bottom, left, right);
            if (tempCollided && !(collidedWith.contains(o))) {
                collidedWith.add(o);
                o.collidedWith.add(this);
            }

            if (collidedWith.contains(o) && !tempCollided){
                collidedWith.remove(o);
            }
        }
        if (collidedWith.isEmpty()){
            collided = false;
        }
        else{
            collided = true;
        }

    }

    public void handleCollisions(){
        if (!collided){
            return;
        }
        else{
            // handle collisions
        }
    }

    public boolean collidesWith(int top, int bottom, int left, int right) {
        if ((top > y && top < (y + height) || bottom > y && bottom < (y + height)) && (left > x && left < (x + height) || right > x && right < (x + height))) {
            return true;
        }
        return false;
    }
}
