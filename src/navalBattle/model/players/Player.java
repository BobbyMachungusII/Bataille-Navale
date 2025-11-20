package navalBattle.model.players;

import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.tools.Bomb;
import navalBattle.model.tools.Sonar;
import navalBattle.model.tools.Torpedo;
import navalBattle.model.tools.Tool;

import java.util.Dictionary;
import java.util.Hashtable;

public class Player {
    private Grid _grid;
    private Dictionary<Class<? extends Tool>, Integer> _tools;
    private Tool _currentTool;
    public Player()
    {
        _grid = new Grid(10,10);
        _tools = new Hashtable<>();
        _tools.put(Torpedo.class, -1);
        _tools.put(Bomb.class, 1);
        _tools.put(Sonar.class, 1);
        _currentTool = new Torpedo();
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
