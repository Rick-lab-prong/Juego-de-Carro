package beachbuggyy;

import java.awt.*;
import java.util.Random;

public class Obstacle {
    private int x, y, width, height;
    private int speed = 6;

    public Obstacle(int panelHeight, int panelWidth) {
        Random r = new Random();
        this.width = 50;
        this.height = 50;
        this.x = panelWidth;
        this.y = r.nextInt(panelHeight - height);
    }

    public void update() { x -= speed; }

    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(x, y, width, height);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}
