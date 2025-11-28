package navalBattle.model.traps;

import navalBattle.model.Obstacle;
import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.players.Player;

public abstract class Trap extends Obstacle {

    public Trap(int length, int width) {
        super(ObstacleType.TRAP, length, width);
    }
}
