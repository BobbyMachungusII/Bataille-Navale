package navalBattle.model.ship;

import navalBattle.model.Obstacle;
import navalBattle.model.ObstacleType;

public class Ship extends Obstacle {
    private ShipType _shipType;
    private int _length;
    //private int _width;
    private int _direction;
    private boolean[] _hit;
    public Ship(ShipType shipT, int length, int direction)
    {
        super(ObstacleType.SHIP);
        this._shipType = shipT;
        this._length = length;
        this._direction = direction;
        this._hit = new boolean[_length];
        for(int i =0 ; i<_length; i++)
        {
            this._hit[i] = false;
        }
    }
    public boolean hit(int pos)
    {
        _hit[pos] = true;
        return isDead();
    }
    public boolean isDead()
    {
        for (boolean b : this._hit) {
            if (!b) {
                return false;
            }
        }
        return true;
    }
    public ShipType getShipType()
    {
        return this._shipType;
    }
    public int getLength()
    {
        return this._length;
    }
    public int getDirection()
    {
        return this._direction;
    }
}
