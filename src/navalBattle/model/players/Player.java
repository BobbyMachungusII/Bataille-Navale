package navalBattle.model.players;

import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.weapons.Bomb;
import navalBattle.model.weapons.Sonar;
import navalBattle.model.weapons.Torpedo;
import navalBattle.model.weapons.Tool;

import java.util.Dictionary;
import java.util.Hashtable;

public class Player {
    private Grid _grid;
    private Dictionary<Tool, Integer> _tools;
    private Tool _currentTool;
    public Player()
    {
        _grid = new Grid(10,10);
        _tools = new Hashtable<>();
        Torpedo t = new Torpedo();
        _tools.put(t, -1);
        _tools.put(new Bomb(), 1);
        _tools.put(new Sonar(), 1);
        _currentTool = t;
    }
    public void useTool(Grid grid, Position pos)
    {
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
    public Grid getGrid()
    {
        return _grid;
    }
}
