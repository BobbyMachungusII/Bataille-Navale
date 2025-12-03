package navalBattle.model.tools;

import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.Player;

public class Bomb implements Tool {
    @Override
    public void target(Player offender, Grid gridVictim, Position pos) {
        grid.hit(pos);
        grid.hit( new Position(pos.getX()+1, pos.getY()));
        grid.hit( new Position(pos.getX()-1, pos.getY()));
        grid.hit( new Position(pos.getX(), pos.getY()+1));
        grid.hit( new Position(pos.getX(), pos.getY()-1));
    }
}
