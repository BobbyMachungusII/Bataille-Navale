package navalBattle.model.grid;

import navalBattle.model.obstacles.ObstacleType;
import navalBattle.model.obstacles.Position;

public interface GridObserver {
    void notifyHit(Position p, ObstacleType result);
    void notifySearch(Position p, int result);
}