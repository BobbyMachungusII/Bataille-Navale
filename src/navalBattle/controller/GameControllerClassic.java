package navalBattle.controller;

import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.players.Player;
import navalBattle.model.tools.Tool;
import navalBattle.model.tools.ToolType;

public class GameControllerClassic {
    private Player _j1;
    private Player _j2;
    public GameControllerClassic(Player j1, Player j2)
    {
        _j1 = j1;
        _j2 = j2;
    }
    public void playerAttack(Position p)
    {
        _j1.useTool(_j2, p);
    }
    public void playerSetTool(ToolType t)
    {
        _j1.setCurrentTool(t);
    }
    public int getLengthGrid(int player)
    {
        switch (player)
        {
            case 1-> {
            return _j1.getLengthGrid();
        }
            case 2-> {
            return _j2.getLengthGrid();
        }
            default -> {
            return -1;
        }
        }
    }
    public int getWidthGrid(int player)
    {
        switch (player)
        {
            case 1-> {
                return _j1.getWidthGrid();
            }
            case 2-> {
                return _j2.getWidthGrid();
            }
            default -> {
                return -1;
            }
        }
    }
    public ObstacleType getObsTypePos(int player, Position p)
    {
        switch (player)
        {
            case 1-> {
                return _j1.getObsTypePos(p);
            }
            case 2-> {
                return _j2.getObsTypePos(p);
            }
            default -> {
                return null;
            }
        }
    }
    public int getNbTool(int player, ToolType t)
    {
        switch (player)
        {
            case 1 -> {
                return _j1.getNbTool(t);
            }
            case 2 -> {
                return _j2.getNbTool(t);
            }
            case default -> {return -1;}
        }
    }
    public void setUpGame(int gridSize, boolean islandMode, boolean islandSize, boolean iaSmart)
    {

    }
    public boolean onePlayerLoose()
    {
        return _j1.isDead() || _j2.isDead();
    }
    public int whoWin()
    {
        if(_j1.isDead())
        {
            return 2;
        }
        else {
            return 1;
        }
    }
}