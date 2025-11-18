package navalBattle.model.weapons;

import navalBattle.model.Position;
import navalBattle.model.grid.Grid;

public interface Tool {
    public void target(Grid grid, Position pos);
}
