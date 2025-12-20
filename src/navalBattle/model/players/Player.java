package navalBattle.model.players;

import navalBattle.model.obstacles.Obstacle;
import navalBattle.model.obstacles.ObstacleType;
import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.grid.GridObserver;
import navalBattle.model.tools.ToolType;
import navalBattle.model.tools.Torpedo;
import navalBattle.model.tools.Tool;

import java.util.Dictionary;
import java.util.Hashtable;


public abstract class Player {
    protected Grid _grid;
    protected Dictionary<ToolType, Integer> _tools;
    protected Tool _currentTool;
    public Player(Grid g, Hashtable<ToolType, Integer> tools)
    {
        _grid = g;
        _tools = tools; // Change selon le mode de jeu (Tout les armes en mode normal, que les torpilles en mode île)
        _currentTool = new Torpedo();
    }

    public abstract boolean useTool(Player victim, Position pos);

    public void setCurrentTool(Tool tool)
    {
        if(_tools.get(tool.getType())!=0)
        {
            _currentTool = tool;
        }
    }
    public void addTool(ToolType tool)
    {
        if(tool != ToolType.TORPEDO && tool != null) {
            _tools.put(tool, _tools.get(tool) + 1);
        }
    }
    public void decrementTool()
    {
        ToolType t = _currentTool.getType();
        if(t != ToolType.TORPEDO)
        {
            _tools.put(t, _tools.get(t) - 1);
            if(_tools.get(t) == 0)
            {
                _currentTool = new Torpedo();
            }
        }
    }
    public void addObsRand(Obstacle obs){
        _grid.addObsRand(obs);
    }
    public boolean isDead()
    {
        return _grid.allShipDead();
    }
    public void addGridObserver(GridObserver obs)
    {
        _grid.addObserver(obs);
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
