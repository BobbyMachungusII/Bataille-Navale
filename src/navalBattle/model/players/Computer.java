package navalBattle.model.players;

import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.iaStrategy.IaStrategy;
import navalBattle.model.tools.TargetReturn;
import navalBattle.model.tools.ToolType;

import java.util.Hashtable;

public class Computer extends Player {
    private IaStrategy strat;

    public Computer(Grid g, Hashtable<ToolType, Integer> tools, IaStrategy strat) {
        super(g, tools);
        this.strat = strat;
    }

    public void useTool(Player victim)
    {
        this.useTool(victim, strat.getTarget());
    }

    @Override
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
            if(end)
            {
                return false;
            }
        }
        TargetReturn tr = new TargetReturn(null);
        tr.setReturnVal(-1);
        while (tr.getReturnVal()==-1) {
            pos = strat.getTarget();
            tr = _currentTool.target(this, victim.getGrid(), pos);
            strat.update(tr);
        }
        decrementTool(_currentTool.getType());
        return tr.getReturnVal() >= 0;
    }
}