package patterns.strategy;

import entities.Enemy;

/**
 * Strategy Pattern interface for top-to-bottom enemy movement behavior.
 */
public interface MovementStrategy {
    void move(Enemy enemy, double dt, int screenWidth);
}
