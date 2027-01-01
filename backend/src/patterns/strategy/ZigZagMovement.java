package patterns.strategy;

import entities.Enemy;

/**
 * Moves an enemy downward with a smooth horizontal wave/zig-zag path (used by Fighters).
 */
public class ZigZagMovement implements MovementStrategy {
    private final double frequency;
    private final double amplitude;

    public ZigZagMovement(double frequency, double amplitude) {
        this.frequency = frequency;
        this.amplitude = amplitude;
    }

    @Override
    public void move(Enemy enemy, double dt, int screenWidth) {
        enemy.setY(enemy.getY() + enemy.getSpeed() * dt);

        double vx = Math.cos(enemy.getAge() * frequency) * amplitude;
        double nextX = enemy.getX() + vx * dt;

        double minX = 8.0;
        double maxX = screenWidth - enemy.getWidth() - 8.0;
        if (nextX < minX) {
            nextX = minX;
        } else if (nextX > maxX) {
            nextX = maxX;
        }
        enemy.setX(nextX);
    }
}
