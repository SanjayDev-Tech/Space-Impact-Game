package core;
import entities.Bullet;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import entities.Player;

public class GameEngine {
    public final double screenWidth = 800;
    public final double screenHeight = 400;

    public final Player player;
    private final List<Bullet> bullets = new ArrayList<>();

    private boolean up, down, left, right, fire;
    private double fireCooldown = 0.0;

    public GameEngine() {
        double startX = (screenWidth - 24) / 2;
        double startY = screenHeight - 36 - 20;
        this.player = new Player(startX, startY);
    }

    public synchronized void setInput(String key, boolean pressed) {
        switch (key) {
            case "up":    up = pressed; break;
            case "down":  down = pressed; break;
            case "left":  left = pressed; break;
            case "right": right = pressed; break;
            case "fire":  fire = pressed; break;
        }
    }

    public synchronized void update(double deltaTime) {
        double dx = 0;
        double dy = 0;

        if (left)  dx -= 1;
        if (right) dx += 1;
        if (up)    dy -= 1;
        if (down)  dy += 1;

        player.move(dx, dy, deltaTime, screenWidth, screenHeight);

        if (fireCooldown > 0) {
            fireCooldown = Math.max(0.0, fireCooldown - deltaTime);
        }
        if (fire && fireCooldown <= 0) {
            double bx = player.x + (player.width / 2.0) - 2;
            double by = player.y - 12;
            bullets.add(new Bullet(bx, by, 4, 12, 480));
            fireCooldown = 0.20;
        }

        for (Bullet b : bullets) {
            b.update(deltaTime);
        }
        bullets.removeIf(b -> !b.isActive());
    }

    public synchronized String getStateJson() {
        StringBuilder bulletsJson = new StringBuilder("[");
        for (int i = 0; i < bullets.size(); i++) {
            if (i > 0) {
                bulletsJson.append(",");
            }
            bulletsJson.append(bullets.get(i).toJson());
        }
        bulletsJson.append("]");

        return String.format(
            Locale.US,
            "{\"x\":%.2f,\"y\":%.2f,\"w\":%.0f,\"h\":%.0f,\"bullets\":%s}",
            player.x, player.y, player.width, player.height, bulletsJson.toString()
        );
    }
}