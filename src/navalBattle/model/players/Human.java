package navalBattle.model.players;

import navalBattle.model.tools.*;

import java.util.Hashtable;
import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.tools.Tool;

import java.util.Hashtable;

public class Human extends Player{


    public Human(Grid g, Hashtable<ToolType, Integer> tools)
    {
        super(g, tools);
    }

    public boolean useTool(Player victim, Position pos)
    {
        TargetReturn tr = _currentTool.target(this, victim.getGrid(),pos);
        return tr.getReturnVal() >= 0;
        // Notify Observers!!
    }
}
