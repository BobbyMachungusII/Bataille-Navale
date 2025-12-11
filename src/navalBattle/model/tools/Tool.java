package navalBattle.model.tools;

import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.Player;

public interface Tool {
    public TargetReturn target(Player offender, Grid gridVictim, Position pos);
}