package navalBattle.model.players;

import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.iaStrategy.IaStrategy;
import navalBattle.model.tools.TargetReturn;
import navalBattle.model.tools.ToolType;

import java.util.Hashtable;

public class Computer extends Player {
    private final IaStrategy strat;

    public Computer(Grid g, Hashtable<ToolType, Integer> tools, IaStrategy strat) {
        super(g, tools);
        this.strat = strat;
    }
    @Override
    public boolean useTool(Player victim, Position pos)
    {
        if(_grid.haveAllSubMarinDestroy() && _tools.get(ToolType.SONAR) != 0)
        {
            boolean end = _currentTool.getType() == ToolType.SONAR;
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