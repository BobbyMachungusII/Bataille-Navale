package navalBattle.model.players.iaStrategy;

import navalBattle.model.obstacles.Position;
import navalBattle.model.tools.TargetReturn;

public interface IaStrategy {
    public Position getTarget();
    public void update(TargetReturn tr);
}
