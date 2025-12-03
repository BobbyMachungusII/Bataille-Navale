package navalBattle.model.grid;

import navalBattle.model.Earth;
import navalBattle.model.Obstacle;
import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.ship.Ship;
import navalBattle.model.tools.Tool;

import java.util.*;
import java.util.function.BiFunction;

import static java.lang.Math.round;

public class Grid
{
    private int _length;
    private int _width;
    private Hashtable<Position, Obstacle> _posObstacle;
    private ArrayList<Position> _posHit;

    public Grid(int length, int width) {
        this._length = length;
        this._width = width;
        this._posObstacle = new Hashtable<>();
        this._posHit = new ArrayList<>();
    }

    public boolean addObs(Obstacle obs, Position pos, int dir) {
        int length = obs.getLength();
        int width = obs.getWidth();

        List<Position> toOccupy = new ArrayList<>();

        // Fonction utilitaire compacte pour calculer la case selon la direction
        BiFunction<Integer, Integer, Position> rotated = (dx, dy) -> {
            int x = pos.getX();
            int y = pos.getY();

            return switch (dir % 4) {
                case 0 -> new Position(x + dx, y - dy);        // haut
                case 1 -> new Position(x + dy, y + dx);        // droite
                case 2 -> new Position(x + dx, y + dy);        // bas
                case 3 -> new Position(x - dy, y + dx);        // gauche
                default -> pos;
            };
        };
        for (int dx = 0; dx < width; dx++) {
            for (int dy = 0; dy < length; dy++) {

                Position p = rotated.apply(dx, dy);

                // Vérification via fit()
                if (!fit(p)) {
                    throw new IllegalArgumentException("Obstacle hors-grille : " + p);
                }

                // Vérification collision
                if (_posObstacle.containsKey(p)) {
                    throw new IllegalStateException("Case déjà occupée : " + p);
                }

                toOccupy.add(p);
            }
        }
        // Ajout final
        for (Position p : toOccupy) {
            _posObstacle.put(p, obs);
        }
        return true;
    }
    public boolean fit(Position pos)
    {
        int x = pos.getX();
        int y = pos.getY();
        return x > 0 && y > 0 && x <= this._length && y <= this._width;
    }
    public void hit(Position pos)
    {
        if (!this._posHit.contains(pos)) {
            if (this._posObstacle.containsKey(pos)) {
                Obstacle obs = this._posObstacle.get(pos);
                switch (obs.getObsType()) {
                    case SHIP -> ((Ship) obs).hit();
                    // case TRAP -> ((Trap)obs)obs.
                    default -> throw new IllegalStateException("obstacle inconnu ");
                }
            }
        }
    }

    public boolean search(Position pos, ObstacleType type)
    {
        if (!this._posHit.contains(pos)) {
            if (this._posObstacle.containsKey(pos)) {
                return getTypeObsPos(pos) == type;
            }
        }
        return false;
    }

    public Tool dig(Position pos)
    {
        if(this._posObstacle.get(pos).getObsType() == ObstacleType.EARTH)
        {
            return ((Earth)_posObstacle.get(pos)).getTool();
        }
        return null;
    }
    public ObstacleType getTypeObsPos(Position p)
    {
        if(this._posObstacle.containsKey(p))
        {
            return this._posObstacle.get(p).getObsType();
        }
        return null;
    }

    public void initIsland()
    {
        for (int i = round(_length/100 * 40) ; i < round(_length/100 * 70) ; i++)
        {
            for (int j = round(_width/100 * 40) ; j < round(_width/100 * 70) ; j++)
            {
                addObs(new Earth(1,1), new Position(i,j), 0);
            }
        }
    }
}
