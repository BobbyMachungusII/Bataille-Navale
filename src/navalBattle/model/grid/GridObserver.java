package navalBattle.model.grid;

import navalBattle.model.Position;

public interface GridObserver {
    void notifyHit(Position p, int result);
}