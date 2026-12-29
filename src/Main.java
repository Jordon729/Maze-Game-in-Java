import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.HashSet;

public class Main extends Thread implements KeyListener {
    public JFrame frame;
    public Graphics g;
    public ArrayList<GameObject> objects;
    public MainCharacter mc;
    public HashSet<String> keysPressed;


    public static void main(String[] args) {
        Main m = new Main();
        m.start();

    }
    public Main(){

        frame = new JFrame();
        Canvas c = new Canvas();
        frame.add(c);
        frame.setAutoRequestFocus(true);
        frame.setBounds(0,0,1920,1080);
        frame.setVisible(true);

        g = c.getGraphics();

        keysPressed = new HashSet<String>();

        objects = new ArrayList<GameObject>();
        mc = new MainCharacter();
        objects.add(mc);

        for (int i = 0; i < 10; i++){
            objects.add(new GameObject((int)(Math.random() * 1010), (int)(Math.random() * 1010), 200,200));
        }

        frame.addKeyListener(this);
    }
    public void run(){

        while(true){
        tick();
        render();
        try {
            sleep(20);
        } catch (InterruptedException e) {
            System.out.println(e.getStackTrace());
        }
    }}


    public void tick(){
        movement();
    }
    public void render(){
        g.setColor(Color.white);
        g.fillRect(0,0, 2000,5000);
        for (GameObject o : objects){
            o.draw(g, mc);
        }
        frame.repaint();
    }

    // Implement the keyPressed method
    @Override
    public void keyPressed(KeyEvent e) {
        String keychr = KeyEvent.getKeyText(e.getKeyCode());
        keysPressed.add(keychr);
    }

    // Implement the keyReleased method
    @Override
    public void keyReleased(KeyEvent e) {
        String keychr = KeyEvent.getKeyText(e.getKeyCode());
        keysPressed.remove(keychr);
    }

    public void movement(){
        for (String k : keysPressed){
            if (k.equals("W")){
                mc.y += 10;
            }
            else if(k.equals("S")){
                mc.y -= 10;
            }
            else if(k.equals("A")){
                mc.x += 10;
            }
            else if(k.equals("D")){
                mc.x -= 10;
            }
        }
    }

    // Implement the keyTyped method
    @Override
    public void keyTyped(KeyEvent e) {
    }
}


