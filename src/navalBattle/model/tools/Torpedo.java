package navalBattle.model.tools;

import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.Player;

public class Torpedo extends Tool {
    public Torpedo()
    {
        super(ToolType.TORPEDO);
    }
    @Override
    public TargetReturn target(Player offender, Grid gridVictim, Position pos)
    {
        TargetReturn tr = new TargetReturn(TargetType.SHOOT);
        tr.setReturnVal(0);
        if (gridVictim.hit(offender, pos))
        {
            tr.incrementReturnVal();
            if (gridVictim.shipDead(pos)) tr.setSunk(true);
        }
        return tr;
    }
}