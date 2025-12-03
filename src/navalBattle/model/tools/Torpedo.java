package navalBattle.model.tools;

import navalBattle.model.Position;
import navalBattle.model.grid.Grid;
import navalBattle.model.players.Player;

public class Torpedo implements Tool {
    @Override
    public void target(Player offender, Grid gridVictim, Position pos) {
        grid.hit(pos);
    }
}