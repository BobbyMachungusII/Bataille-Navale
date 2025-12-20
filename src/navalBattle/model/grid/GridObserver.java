package navalBattle.model.grid;

import navalBattle.model.obstacles.Position;

public interface GridObserver {
    void notifyHit(Position p, int result);
}