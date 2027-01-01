package entities;

public class Bullet {
    private double x;
    private double y;
    private double w;
    private double h;
    private double speed;
    private boolean active;

    public Bullet(double x, double y, double w, double h, double speed) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.speed = speed;
        this.active = true;
    }

    
    public void update(double deltaTime) {
        if (!active) return;

       
        y -= speed * deltaTime;

      
        if (y + h < 0) {
            active = false;
        }
    }

   
    public double getX() { return x; }
    public double getY() { return y; }
    public double getW() { return w; }
    public double getH() { return h; }
    public double getSpeed() { return speed; }
    public boolean isActive() { return active; }

   
    public void deactivate() {
        this.active = false;
    }

  
    public String toJson() {
        return String.format(
            "{\"x\":%.2f,\"y\":%.2f,\"w\":%.2f,\"h\":%.2f}",
            x, y, w, h
        );
    }
}