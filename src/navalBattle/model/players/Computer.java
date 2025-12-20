package navalBattle.model.players;

import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.iaStrategy.IaStrategy;
import navalBattle.model.tools.Tool;
import navalBattle.model.tools.ToolType;

import java.util.Hashtable;

public class Computer extends Player {
    private IaStrategy strat;

    public Computer(Grid g, Hashtable<ToolType, Integer> tools, IaStrategy strat) {
        super(g, tools);
        this.strat = strat;
    }

    public void useTool(Player victim) {
        this.useTool(victim, strat.getTarget());
    }

    @Override
    public void useTool(Player victim, Position pos)
    {
        _currentTool.target(this, victim.getGrid(),pos);
    }
}