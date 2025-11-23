package navalBattle.model.ship;

import navalBattle.model.Obstacle;
import navalBattle.model.ObstacleType;

public class Ship extends Obstacle {
    private ShipType _shipType;
    private int _pv;
    public Ship(ShipType shipT, int length,int witdh, int direction)
    {
        super(ObstacleType.SHIP, length, witdh);
        this._shipType = shipT;
        _pv = _length*_width;

    }
    public void hit()
    {
        _pv--;
    }
    public ShipType getShipType()
    {
        return this._shipType;
    }
}
