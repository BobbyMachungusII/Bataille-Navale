package navalBattle.model;

public class Obstacle {
    private ObstacleType _type;
    protected int _length;
    protected int _width;
    protected int _direction;
    public Obstacle(ObstacleType t, int length, int width, int direction)
    {
        this._type = t;
        this._length = length;
        this._width = width;
        this._direction = direction;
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
    public int getDirection()
    {
        return this._direction;
    }
}
