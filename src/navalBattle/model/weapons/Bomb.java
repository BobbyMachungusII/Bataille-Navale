package navalBattle.model.weapons;

import navalBattle.model.Position;
import navalBattle.model.grid.Grid;

public class Bomb implements Tool {
    @Override
    public void target(Grid grid, Position pos) {
        grid.hit(pos);
        grid.hit( new Position(pos.getX()+1, pos.getY()));
        grid.hit( new Position(pos.getX()-1, pos.getY()));
        grid.hit( new Position(pos.getX(), pos.getY()+1));
        grid.hit( new Position(pos.getX(), pos.getY()-1));
    }
}
