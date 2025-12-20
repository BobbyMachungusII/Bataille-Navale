package navalBattle.model.players;

import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.tools.ToolType;
import navalBattle.model.tools.Torpedo;
import navalBattle.model.tools.Tool;

import java.util.Dictionary;
import java.util.Hashtable;


public abstract class Player {
    protected Grid _grid;
    protected Dictionary<ToolType, Integer> _tools;
    protected Tool _currentTool;
    public Player(int gridLength, int gridWidth, Hashtable<ToolType, Integer> tools, boolean island, boolean islandSize)
    {
        _grid = new Grid(gridLength,gridWidth);
        _tools = tools; // Change selon le mode de jeu (Tout les armes en mode normal, que les torpilles en mode île)
        _currentTool = new Torpedo();
        if (island)
        {
            _grid.initIsland();
        }
    }

    public abstract void useTool(Player victim, Position pos);

    public void setCurrentTool(Tool tool)
    {
        if(_tools.get(tool.getType())!=0)
        {
            _currentTool = tool;
        }
    }

    public Tool getCurrentTool()
    {
        return _currentTool;
    }

    public void addTool(ToolType tool)
    {
        _tools.put(tool, _tools.get(tool) + 1);
    }
    public boolean isDead()
    {
        return _grid.allShipDead();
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
    public int getNbTool(ToolType t)
    {
        return _tools.get(t);
    }
}
