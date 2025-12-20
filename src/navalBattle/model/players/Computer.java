package navalBattle.model.players;

import navalBattle.model.Position;
import navalBattle.model.players.iaStrategy.IaStrategy;
import navalBattle.model.tools.Tool;
import navalBattle.model.tools.ToolType;

import java.util.Hashtable;

public class Computer extends Player {
    private IaStrategy strat;

    public Computer(int gridLength, int gridWidth, Hashtable<ToolType, Integer> tools, boolean island, boolean islandSize, IaStrategy strat) {
        super(gridLength, gridWidth, tools, island, islandSize);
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