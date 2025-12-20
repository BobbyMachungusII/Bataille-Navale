package navalBattle.model.obstacles.traps;

import navalBattle.model.obstacles.Obstacle;
import navalBattle.model.obstacles.ObstacleType;

public abstract class Trap extends Obstacle {

    public Trap(int length, int width) {
        super(ObstacleType.TRAP, length, width);
    }
}
