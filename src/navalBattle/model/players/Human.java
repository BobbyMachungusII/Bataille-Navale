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


    public Human(int gridLength, int gridWidth, Hashtable<Class<? extends Tool>, Integer> tools, boolean island)
    {
        super(gridLength, gridWidth, tools, island);
    }

    public void useTool(Player victim, Position pos)
    {
        _currentTool.target(this, victim.getGrid(),pos);
        // Notify Observers!!
    }
    public int getNbTool(ToolType t)
    {
        return _tools.get(t);
    }
}
