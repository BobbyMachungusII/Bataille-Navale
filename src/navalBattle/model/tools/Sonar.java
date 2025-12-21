package navalBattle.model.tools;

import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.Player;

public class Sonar extends Tool {
    public Sonar(){super(ToolType.SONAR);}
    @Override
    public TargetReturn target(Player offender, Grid gridVictim, Position pos) {
        TargetReturn tr = new TargetReturn(TargetType.SEARCH);
        tr.setReturnVal(gridVictim.search(pos));
        return tr;
    }
}