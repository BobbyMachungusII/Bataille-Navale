package navalBattle.model.grid;

import navalBattle.model.Obstacle;
import navalBattle.model.Position;

import java.util.Dictionary;

public class Grid {
    private int _length;
    private int _width;
    private Dictionary<Position, Obstacle> _posObstacle;
}
