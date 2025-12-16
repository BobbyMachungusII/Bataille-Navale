package navalBattle.model.players;

import navalBattle.model.tools.ToolType;

public interface HumanObserver {
    void notifyAddTool(ToolType tool, int newValue);
}
