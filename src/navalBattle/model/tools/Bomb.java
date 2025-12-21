package navalBattle.model.tools;

import navalBattle.model.obstacles.ObstacleType;
import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.Player;

import java.util.ArrayList;

public class Bomb extends Tool {
    public Bomb(){super(ToolType.BOMB);}

    public TargetReturn target(Player offender, Grid gridVictim, Position pos) {
        ArrayList<Position> target = new ArrayList<Position>();
        TargetReturn tr = new TargetReturn(TargetType.SHOOT);

        target.add(pos);
        target.add(new Position(pos.getX()+1, pos.getY()));
        target.add(new Position(pos.getX()-1, pos.getY()));
        target.add(new Position(pos.getX(), pos.getY()+1));
        target.add(new Position(pos.getX(), pos.getY()-1));

        for (Position p : target)
        {
            if(gridVictim.getTypeObsPos(p) == ObstacleType.EARTH)
            {
                tr.setReturnVal(-1);
                return tr;
            }
        }

        tr.setReturnVal(0);
        for (Position p : target)
        {
            if(gridVictim.hit(offender, p))
            {
                tr.incrementReturnVal();
                if (gridVictim.shipDead(p)) tr.setSunk(true);
            }
        }

        return tr;
    }
}
