package navalBattle.model.players.iaStrategy;

import navalBattle.model.Position;
import navalBattle.model.players.Player;
import navalBattle.model.tools.TargetReturn;
import navalBattle.model.tools.TargetType;

import java.util.ArrayList;
import java.util.Random;

public class RandStrat implements IaStrategy{

    private ArrayList<Position> _available = new ArrayList<Position>();
    private Position _lastTarget;
    private Random rand = new Random();

    public RandStrat(int gridLenth, int gridWidth){
        for (int i = 0; i < gridLenth; i++){
            for(int j = 0; j < gridWidth; j++){
                _available.add(new Position(i, j));
            }
        }

    }

    public Position getTarget() {
        int i =  rand.nextInt(_available.size());
        _lastTarget = _available.get(i);
        return _lastTarget;
    }

    public void update(TargetReturn tr)
    {
        if (tr.getReturnVal() >= 0) {
            _available.remove(this._lastTarget);
        }
    }
}
