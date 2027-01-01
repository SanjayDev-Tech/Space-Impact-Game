package entities;

public class Player {
    public double x;
    public double y;
    public final double width = 24; 
    public final double height = 36;
    public final double speed = 260; //pixels per second

    public Player(double startX, double startY) {
        this.x = startX;
        this.y = startY;
    }

    public void move(double dx,double dy, double dt, double screenWidth, double screenHeight) {
        x += dx * speed * dt;
        y += dy * speed * dt;

        if (x<0) x = 0;
        if (y<0) y = 0;
        if (x > screenWidth - width) x = screenWidth - width;
        if (y > screenHeight - height) y = screenHeight - height;

        

    }

}