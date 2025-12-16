package navalBattle.model.players.iaStrategy;

import navalBattle.model.Position;
import navalBattle.model.players.Player;
import navalBattle.model.tools.TargetReturn;

public interface IaStrategy {
    public Position getTarget();
    public void update(TargetReturn tr);
}
