package navalBattle.model.players.iaStrategy;

import navalBattle.model.Position;
import navalBattle.model.players.Player;
import navalBattle.model.tools.TargetReturn;
import navalBattle.model.tools.TargetType;

import java.util.ArrayList;
import java.util.Random;

public class SmartStrat implements IaStrategy{

    private ArrayList<Position> _available = new ArrayList<Position>();
    private ArrayList<Position> _poi = new ArrayList<Position>();
    private int _sonarRes = 0;
    private int gridLenth;
    private int gridWidth;
    private Random rand = new Random();
    private Position _lastTarget;

    public SmartStrat(Player player){
        this.gridLenth = player.getLengthGrid();
        this.gridWidth = player.getWidthGrid();
        for (int i = 0; i < gridLenth; i++){
            for(int j = 0; j < gridWidth; j++){
                _available.add(new Position(i, j));
            }
        }
    }

    public Position getTarget() {
        if (_poi.isEmpty()) {
            int i =  rand.nextInt(_available.size());
            _lastTarget = _available.get(i);
        }
        else {
            _lastTarget = _poi.getFirst();
        }
        return _lastTarget;
    }

    public void update(TargetReturn tr)
    {
        int rv = tr.getReturnVal();
        TargetType tt = tr.getType();
        if (rv >= 0)
        {
            if (tt == TargetType.SHOOT)
            {
               _poi.add(_lastTarget);
                _poi.add(new Position(_lastTarget.getX()+1, _lastTarget.getY()));
                _poi.add(new Position(_lastTarget.getX()-1, _lastTarget.getY()));
                _poi.add(new Position(_lastTarget.getX(), _lastTarget.getY()+1));
                _poi.add(new Position(_lastTarget.getX(), _lastTarget.getY()+1));
            }

            if (_poi.contains(_lastTarget))
            {
                _poi.remove(_lastTarget);
            }
            _available.remove(_lastTarget);
        }
    }
}