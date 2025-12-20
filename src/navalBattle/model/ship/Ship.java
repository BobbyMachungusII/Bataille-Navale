package navalBattle.model.ship;

import navalBattle.model.Obstacle;
import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.players.Player;

public class Ship extends Obstacle {
    private ShipType _shipType;
    private int _pv;
    public Ship(ShipType shipT, int length,int witdh)
    {
        super(ObstacleType.SHIP, length, witdh);
        this._shipType = shipT;
        _pv = _length*_width;

    }
    public ShipType getShipType()
    {
        return this._shipType;
    }

    @Override
    public void hit(Player offender, Position pos) {
        _pv--;
    }
    public boolean isDestroyed()
    {
        return _pv <= 0;
    }
}
