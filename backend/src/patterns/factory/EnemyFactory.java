package patterns.factory;

import entities.Enemy;
import java.util.concurrent.ThreadLocalRandom;
import patterns.strategy.StraightMovement;
import patterns.strategy.ZigZagMovement;

/**
 * Factory Pattern class that builds enemies with appropriate stats and MovementStrategy.
 */
public class EnemyFactory {

    public enum EnemyType {
        ASTEROID,
        FIGHTER,
        INTERCEPTOR
    }

    public Enemy createEnemy(EnemyType type, double x, double y, int wave) {
        double waveBoost = 1.0 + Math.min(wave - 1, 8) * 0.08;

        switch (type) {
            case ASTEROID:
                return new Enemy(
                        "ASTEROID",
                        x, y,
                        30, 30,
                        2,
                        15,
                        120.0 * waveBoost,
                        false,
                        0.0,
                        new StraightMovement());

            case INTERCEPTOR:
                return new Enemy(
                        "INTERCEPTOR",
                        x, y,
                        26, 30,
                        2,
                        40,
                        165.0 * waveBoost,
                        true,
                        0.7,
                        new ZigZagMovement(4.2, 165.0));

            case FIGHTER:
            default:
                return new Enemy(
                        "FIGHTER",
                        x, y,
                        28, 28,
                        1,
                        25,
                        140.0 * waveBoost,
                        true,
                        1.0,
                        new ZigZagMovement(3.0, 115.0));
        }
    }

    public Enemy spawnRandomEnemy(int screenWidth, int screenHeight, int wave) {
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        double roll = rng.nextDouble();

        EnemyType type;
        if (wave >= 2 && roll > 0.72) {
            type = EnemyType.INTERCEPTOR;
        } else if (roll > 0.42) {
            type = EnemyType.FIGHTER;
        } else {
            type = EnemyType.ASTEROID;
        }

        double x = 16 + rng.nextDouble(Math.max(1, screenWidth - 58));
        Enemy enemy = createEnemy(type, x, -28.0, wave);
        enemy.setScreenBounds(screenWidth, screenHeight);
        return enemy;
    }
}
