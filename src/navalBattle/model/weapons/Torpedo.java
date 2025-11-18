package navalBattle.model.weapons;

import navalBattle.model.Position;
import navalBattle.model.grid.Grid;

public class Torpedo implements Tool {
    @Override
    public void target(Grid grid, Position pos) {
        grid.hit(pos);
    }
}
