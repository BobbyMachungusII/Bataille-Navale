package navalBattle.model;

import navalBattle.model.players.Player;
import navalBattle.model.tools.Tool;

public class Earth extends Obstacle{
    private Tool _tool;

    public Earth(int length, int width) {
        super(ObstacleType.EARTH, length, width);
    }
    public Tool getTool()
    {
        return this._tool;
    }
    @Override
    public void hit(Player offender, Position pos) {
        offender.addTool(this._tool);
    }
}
