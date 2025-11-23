package navalBattle.model.players;

import navalBattle.model.Earth;
import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.tools.Bomb;
import navalBattle.model.tools.Sonar;
import navalBattle.model.tools.Torpedo;
import navalBattle.model.tools.Tool;

import java.util.Dictionary;
import java.util.Hashtable;

import static java.lang.Math.round;

public class Player {
    private Grid _grid;
    private Dictionary<Class<? extends Tool>, Integer> _tools;
    private Tool _currentTool;
    public Player(int gridLength, int gridWidth, Hashtable<Class<? extends Tool>, Integer> tools, boolean island)
    {
        _grid = new Grid(gridLength,gridWidth);
        _tools = tools; // Change selon le mode de jeu (Tout les armes en mode normal, que les torpèdes en mode île)
        _currentTool = new Torpedo();
        if (island)
        {
            _grid.initIsland();
        }
    }

    public void useTool(Grid grid, Position pos)
    {
        if(grid.getTypeObsPos(pos) == ObstacleType.EARTH)
        {
            this.addTool(grid.dig(pos));
        }
        _currentTool.target(grid,pos);
    }
    public boolean setCurrentTool(Tool tool)
    {
        if(_tools.get(tool)>0)
        {
            _currentTool = tool;
            return true;
        }
        return false;
    }
    public void addTool(Tool tool)
    {
        Class<? extends Tool> type = tool.getClass();
        _tools.put(type, _tools.get(type) + 1);
    }
    public Grid getGrid()
    {
        return _grid;
    }
}
