package navalBattle.model.tools;

import navalBattle.model.obstacles.ObstacleType;
import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.Player;

public class Sonar extends Tool {
    public Sonar(){super(ToolType.SONAR);}
    @Override
    public TargetReturn target(Player offender, Grid gridVictim, Position pos) {
        TargetReturn tr = new TargetReturn(TargetType.SEARCH);
        tr.setReturnVal(0);
        for (int i = pos.getX(); i < pos.getX() + 3 ; i++)
        {
            for (int j = pos.getY(); j < pos.getY() + 3 ; i++)
            {
                if(gridVictim.search(new Position(i,j), ObstacleType.SHIP))
                {
                    tr.setReturnVal(i);
                }
            }
        }
        return tr;
    }
}