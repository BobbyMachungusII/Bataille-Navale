package navalBattle.model.traps;

import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.players.Player;

public class BlackHole extends Trap{
    public BlackHole(ObstacleType t, int length, int width) {
        super(t, length, width);
    }
    @Override
    public void hit(Player offender, Position pos) {
        offender.useTool(offender.getGrid(),pos);
    }
}
