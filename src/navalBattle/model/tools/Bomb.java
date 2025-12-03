package navalBattle.model.tools;

import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.grid.Grid;

public class Bomb implements Tool {
    @Override
    public TargetReturn target(Grid grid, Position pos) {
        TargetReturn returnValHit = new TargetReturn(TargetType.SHOOT);

        grid.search(pos, ObstacleType.EARTH);
        grid.search( new Position(pos.getX()+1, pos.getY()), ObstacleType.EARTH);
        grid.search( new Position(pos.getX()-1, pos.getY()), ObstacleType.EARTH);
        grid.search( new Position(pos.getX(), pos.getY()+1), ObstacleType.EARTH);
        grid.search( new Position(pos.getX(), pos.getY()-1), ObstacleType.EARTH);
        grid.hit(pos);
        grid.hit( new Position(pos.getX()+1, pos.getY()));
        grid.hit( new Position(pos.getX()-1, pos.getY()));
        grid.hit( new Position(pos.getX(), pos.getY()+1));
        grid.hit( new Position(pos.getX(), pos.getY()-1));
    }
}
