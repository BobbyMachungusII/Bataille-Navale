package navalBattle.model.obstacles.ship;

import navalBattle.model.obstacles.Obstacle;
import navalBattle.model.obstacles.ObstacleType;
import navalBattle.model.obstacles.Position;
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
    public ObstacleType hit(Player offender, Position pos) {
        _pv--;
        return _type;
    }
    public boolean isDestroyed()
    {
        return _pv <= 0;
    }
}
