package navalBattle.model.players;

import navalBattle.model.tools.Tool;
import navalBattle.model.tools.ToolType;

import java.util.Hashtable;
import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.tools.Tool;
import navalBattle.model.tools.Torpedo;

import java.util.Hashtable;

public class Human extends Player{


    public Human(Grid g, Hashtable<ToolType, Integer> tools)
    {
        super(g, tools);
    }

    public void useTool(Player victim, Position pos)
    {
        _currentTool.target(this, victim.getGrid(),pos);
        // Notify Observers!!
    }
}
