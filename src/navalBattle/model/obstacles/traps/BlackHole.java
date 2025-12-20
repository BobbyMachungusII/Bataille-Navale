package navalBattle.model.obstacles.traps;

import navalBattle.model.obstacles.Position;
import navalBattle.model.players.Player;

public class BlackHole extends Trap{
    public BlackHole(int length, int width) {
        super(length, width);
    }
    @Override
    public void hit(Player offender, Position pos) {
        offender.useTool(offender,pos);
    }
}
