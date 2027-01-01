package patterns.strategy;

import entities.Enemy;

/**
 * Moves an enemy straight down from top to bottom (used by Asteroids).
 */
public class StraightMovement implements MovementStrategy {
    @Override
    public void move(Enemy enemy, double dt, int screenWidth) {
        enemy.setY(enemy.getY() + enemy.getSpeed() * dt);
    }
}
