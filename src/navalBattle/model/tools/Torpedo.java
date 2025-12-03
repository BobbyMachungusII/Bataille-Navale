package navalBattle.model.tools;

import navalBattle.model.Position;
import navalBattle.model.grid.Grid;

import java.lang.annotation.Target;

public class Torpedo implements Tool {

    @Override
    public TargetReturn target(Grid grid, Position pos) {
        grid.hit(pos);
    }
}