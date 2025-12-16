package navalBattle.model.players;

import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.tools.Torpedo;
import navalBattle.model.tools.Tool;

import java.util.Dictionary;
import java.util.Hashtable;


public class Player {
    private Grid _grid;
    protected Dictionary<Class<? extends Tool>, Integer> _tools;
    private Tool _currentTool;
    public Player(int gridLength, int gridWidth, Hashtable<Class<? extends Tool>, Integer> tools, boolean island)
    {
        _grid = new Grid(gridLength,gridWidth);
        _tools = tools; // Change selon le mode de jeu (Tout les armes en mode normal, que les torpilles en mode île)
        _currentTool = new Torpedo();
        if (island)
        {
            _grid.initIsland();
        }
    }

    public void useTool(Player victim, Position pos)
    {
        _currentTool.target(this, victim.getGrid(),pos);
    }
    public void setCurrentTool(Tool tool)
    {
        if(_tools.get(tool)>0)
        {
            _currentTool = tool;
        }
    }

    public void addTool(Tool tool)
    {
        Class<? extends Tool> type = tool.getClass();
        _tools.put(type, _tools.get(type) + 1);
    }
    public ObstacleType getObsTypePos(Position p)
    {
        return _grid.getTypeObsPos(p);
    }
    public int getLengthGrid()
    {
        return _grid.getLength();
    }
    public int getWidthGrid()
    {
        return _grid.getWidth();
    }
    public Grid getGrid()
    {
        return _grid;
    }
}
