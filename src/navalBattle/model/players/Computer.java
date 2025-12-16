package navalBattle.model.players;

import navalBattle.model.Position;
import navalBattle.model.players.iaStrategy.IaStrategy;
import navalBattle.model.tools.Tool;

import java.util.Hashtable;

public class Computer extends Player {
    private IaStrategy strat;

    public Computer(int gridLength, int gridWidth, Hashtable<Class<? extends Tool>, Integer> tools, boolean island, IaStrategy strat) {
        super(gridLength, gridWidth, tools, island);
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