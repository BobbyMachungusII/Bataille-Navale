package navalBattle.model.traps;

import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.players.Player;

public class Tornado extends Trap{
    public Tornado(ObstacleType t, int length, int width) {
        super(t, length, width);
    }
    @Override
    public void hit(Player offender, Position pos) {
        return;
    }
}
