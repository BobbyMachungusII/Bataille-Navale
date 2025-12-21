package navalBattle.model.obstacles;

import navalBattle.model.Position;
import navalBattle.model.players.Player;

public abstract class Obstacle {
    protected ObstacleType _type;
    protected int _length;
    protected int _width;
    public Obstacle(ObstacleType t, int length, int width)
    {
        this._type = t;
        this._length = length;
        this._width = width;
    }
    public ObstacleType getObsType()
    {
        return this._type;
    }
    public int getLength()
    {
        return this._length;
    }
    public int getWidth() {return  this._width;}
    public abstract ObstacleType hit(Player offender, Position pos);
}
