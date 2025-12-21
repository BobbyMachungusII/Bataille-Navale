package navalBattle.model.obstacles;

import navalBattle.model.Position;
import navalBattle.model.players.Player;
import navalBattle.model.tools.ToolType;

public class Earth extends Obstacle{
    private ToolType _tool;

    public Earth(int length, int width) {
        super(ObstacleType.EARTH, length, width);
    }
    public ToolType getTool()
    {
        return this._tool;
    }
    public void setTool(ToolType tool)
    {
        this._tool = tool;
    }
    @Override
    public ObstacleType hit(Player offender, Position pos) {
        offender.addTool(this._tool);
        return _type;
    }
}