package navalBattle.model.tools;

import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.Player;

public class Bomb extends Tool {
    public Bomb(){super(ToolType.BOMB);}
    public TargetReturn target(Player offender, Grid gridVictim, Position pos) {
        TargetReturn tr = new TargetReturn(TargetType.SHOOT);
        tr.setReturnVal(0);
        if (
        gridVictim.search(pos, ObstacleType.EARTH) ||
        gridVictim.search(new Position(pos.getX()+1, pos.getY()), ObstacleType.EARTH) ||
        gridVictim.search(new Position(pos.getX()-1, pos.getY()), ObstacleType.EARTH) ||
        gridVictim.search(new Position(pos.getX(), pos.getY()+1), ObstacleType.EARTH) ||
        gridVictim.search(new Position(pos.getX(), pos.getY()-1), ObstacleType.EARTH)
        )
        {
            tr.setReturnVal(-1);
            return tr;
        }
        if (gridVictim.hit(offender, pos)) tr.incrementReturnVal();
        if (gridVictim.hit(offender, new Position(pos.getX()+1, pos.getY()))) tr.incrementReturnVal();
        if (gridVictim.hit(offender, new Position(pos.getX()-1, pos.getY()))) tr.incrementReturnVal();
        if (gridVictim.hit(offender, new Position(pos.getX(), pos.getY()+1))) tr.incrementReturnVal();
        if (gridVictim.hit(offender, new Position(pos.getX(), pos.getY()-1))) tr.incrementReturnVal();
        return tr;
    }
}
