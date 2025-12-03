package navalBattle.model.tools;

import navalBattle.model.Position;
import navalBattle.model.grid.Grid;

public interface Tool {

    public TargetReturn target(Grid grid, Position pos);
}