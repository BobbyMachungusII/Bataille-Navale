package navalBattle.model.ship;

import navalBattle.model.Obstacle;
import navalBattle.model.ObstacleType;

public class Ship extends Obstacle {
    private ShipType _shipType;
    private int _pv;
    public Ship(ShipType shipT, int length,int witdh, int direction)
    {
        super(ObstacleType.SHIP, length, witdh, direction);
        this._shipType = shipT;
        _pv = _length*_width;

    }
    public boolean hit()
    {
        _pv--;
        return isDead();
    }
    public boolean isDead()
    {
        return _pv==0;
    }
    public ShipType getShipType()
    {
        return this._shipType;
    }
}
