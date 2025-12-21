package navalBattle.model.players;

import navalBattle.model.grid.Direction;
import navalBattle.model.obstacles.Obstacle;
import navalBattle.model.tools.*;

import java.util.ArrayList;
import java.util.Hashtable;
import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.Grid;

public class Human extends Player{

    private ArrayList<HumanObserver> _observers;
    public Human(Grid g, Hashtable<ToolType, Integer> tools)
    {
        super(g, tools);
        _observers = new ArrayList<>();
    }
    public void addHumanObs(HumanObserver obs)
    {
        _observers.add(obs);
    }
    public boolean useTool(Player victim, Position pos)
    {
        if(_grid.haveAllSubMarinDestroy())
        {
            boolean end = false;
            if (_currentTool.getType() == ToolType.SONAR)
            {
                end = true;
            }
            decrementTool(ToolType.SONAR);
            notifyObserverDecrement(ToolType.SONAR);
            if(end)
            {
                return false;
            }
        }
        TargetReturn tr = _currentTool.target(this, victim.getGrid(),pos);
        if(tr.getReturnVal() >= 0)
        {
            ToolType oldTool = _currentTool.getType();
            decrementTool(oldTool);
            notifyObserverDecrement(oldTool);
        }
        return tr.getReturnVal() >= 0;
    }

    @Override
    public void addTool(ToolType tool) {
        super.addTool(tool);
        notifyObserverAddTool(tool);
    }
    public boolean addObs(Obstacle obs, Position p, Direction dir)
    {
        return _grid.addObs(obs,p,dir);
    }
    private void notifyObserverAddTool(ToolType tool)
    {
        if(tool != ToolType.TORPEDO && tool != null){
            for (HumanObserver obs : _observers)
            {
                obs.notifyAddTool(tool, _tools.get(tool));
            }
        }
    }
    private void notifyObserverDecrement(ToolType oldToolSelect)
    {
        if(oldToolSelect != ToolType.TORPEDO){
            for (HumanObserver obs : _observers)
            {
                obs.notifyDecrement(oldToolSelect, _tools.get(oldToolSelect), _currentTool.getType());
            }
        }
    }
}
