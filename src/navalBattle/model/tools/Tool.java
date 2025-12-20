package navalBattle.model.tools;

import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.Player;

public abstract class Tool {
    private ToolType _type;
    protected Tool(ToolType t)
    {
        _type = t;
    }
    public ToolType getType()
    {
        return _type;
    }
    public abstract TargetReturn target(Player offender, Grid gridVictim, Position pos);
}