package navalBattle.model.grid;

import navalBattle.model.obstacles.Earth;
import navalBattle.model.obstacles.Obstacle;
import navalBattle.model.obstacles.ObstacleType;
import navalBattle.model.obstacles.Position;
import navalBattle.model.obstacles.ship.ShipType;
import navalBattle.model.players.Player;
import navalBattle.model.obstacles.ship.Ship;
import navalBattle.model.tools.ToolType;

import java.util.*;
import java.util.function.BiFunction;

import static java.lang.Math.round;

public class Grid
{
    private int _length;
    private int _width;
    private HashMap<Position, Obstacle> _posObstacle;
    private ArrayList<Position> _posHit;
    private ArrayList<GridObserver> _observers;

    public Grid(int length, int width, boolean islandMode, boolean islandSize) {
        this._length = length;
        this._width = width;
        this._posObstacle = new HashMap<>();
        this._posHit = new ArrayList<>();
        this._observers = new ArrayList<>();
        if(islandSize)
        {
            initIslandProp();
        }
        else if(islandMode) {
            initIsland();
        }
    }
    public void addObserver(GridObserver obs)
    {
        _observers.add(obs);
    }
    public boolean addObs(Obstacle obs, Position pos, Direction dir) {
        int length = obs.getLength();
        int width = obs.getWidth();

        List<Position> toOccupy = new ArrayList<>();

        // Fonction utilitaire compacte pour calculer la case selon la direction
        BiFunction<Integer, Integer, Position> rotated = (dx, dy) -> {
            int x = pos.getX();
            int y = pos.getY();

            return switch (dir) {
                case NORTH -> new Position(x + dx, y - dy);
                case EAST -> new Position(x + dy, y + dx);
                case SOUTH -> new Position(x + dx, y + dy);
                case WEST -> new Position(x - dy, y + dx);
                default -> pos;
            };
        };
        for (int dx = 0; dx < width; dx++) {
            for (int dy = 0; dy < length; dy++) {

                Position p = rotated.apply(dx, dy);

                // Vérification via fit()
                if (!fit(p)) {
                    return false;
                }

                // Vérification collision
                if (_posObstacle.containsKey(p)) {
                    return false;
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
    public void addObsRand(Obstacle obs)
    {
        Random r = new Random();
        boolean end = false;
        while(!end)
        {
            end = addObs(obs, Position.getRandPos(_length,_width), getDirectionByInt(r.nextInt(4)));
        }
    }
    public boolean fit(Position pos)
    {
        int x = pos.getX();
        int y = pos.getY();
        return x > 0 && y > 0 && x <= this._length && y <= this._width;
    }
    public boolean hit(Player offender, Position pos)
    {
        if (!this._posHit.contains(pos)) {
            if (this._posObstacle.containsKey(pos)) {
                Obstacle obs = this._posObstacle.get(pos);
                _posHit.add(pos);
                navalBattle.model.obstacles.ObstacleType tObs = obs.hit(offender, pos);
                notifyObsHit(pos,tObs);
                return true;
            }
        }
        else if (this._posHit.contains(pos) && this._posObstacle.containsKey(pos))
        {
            return false;
        }
        notifyObsHit(pos,ObstacleType.WATER);
        return false;
    }

    public int search(Position pos)
    {
        int cpt = 0;

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {

                Position p = new Position(
                        pos.getX() + dx,
                        pos.getY() + dy
                );

                // sécurité : reste dans la grille
                if (!fit(p)) {
                    continue;
                }

                if (!_posHit.contains(p) &&
                        _posObstacle.containsKey(p) &&
                        (getTypeObsPos(p) == ObstacleType.SHIP ||
                                getTypeObsPos(p) == ObstacleType.TRAP)) {

                    cpt++;
                }
            }
        }

        notifySearch(pos, cpt);
        return cpt;
    }
    public ObstacleType getTypeObsPos(Position p)
    {
        if(this._posObstacle.containsKey(p))
        {
            return this._posObstacle.get(p).getObsType();
        }
        return null;
    }

    private void notifyObsHit(Position p, ObstacleType result)
    {
        if(!fit(p))
        {
            return;
        }
        for (GridObserver observer : _observers) {
            observer.notifyHit(p, result);
        }
    }
    private void notifySearch(Position p, int result)
    {
        if(!fit(p))
        {
            return;
        }
        for (GridObserver observer : _observers) {
            observer.notifySearch(p, result);
        }
    }
    public void initIslandProp()
    {
        int startX = (int) Math.floor(_length * 0.4);
        int endX   = (int) Math.ceil(_length * 0.8);

        int startY = (int) Math.floor(_width * 0.4);
        int endY   = (int) Math.ceil(_width * 0.8);

        List<Position> islandPositions = new ArrayList<>();

        for (int i = startX; i < endX; i++) {
            for (int j = startY; j < endY; j++) {
                Position p = new Position(i, j);
                addObs(new Earth(1,1), new Position(i,j), Direction.NORTH);
                islandPositions.add(p);
            }
        }

        // ===== AJOUT DE 2 TOOLTYPE ALEATOIRES =====
        Collections.shuffle(islandPositions);

        ToolType[] tools = {ToolType.BOMB,ToolType.SONAR};

        addTool(tools[0], islandPositions.get(0));
        addTool(tools[1], islandPositions.get(1));
    }
    public void initIsland()
    {
        int islandSize = 4;

        // position de départ pour centrer l'île
        int startX = (_length / 2) - (islandSize / 2);
        int startY = (_width  / 2) - (islandSize / 2);

        // Liste des positions de l'île
        List<Position> islandPositions = new ArrayList<>();

        for (int x = startX; x < startX + islandSize; x++) {
            for (int y = startY; y < startY + islandSize; y++) {

                Position p = new Position(x + 1, y + 1);
                addObs(new Earth(1, 1), p, Direction.NORTH);
                islandPositions.add(p);
            }
        }

        // ===== AJOUT DE 2 TOOLTYPE ALEATOIRES =====
        Collections.shuffle(islandPositions);

        ToolType[] tools = {ToolType.BOMB,ToolType.SONAR};
        Random rand = new Random();

        addTool(tools[0], islandPositions.get(0));
        addTool(tools[1], islandPositions.get(1));
    }
    private void addTool(ToolType t, Position islandPosition)
    {
        ((Earth)_posObstacle.get(islandPosition)).setTool(t);
    }
    public boolean allShipDead()
    {
        for (Obstacle obs : this._posObstacle.values()) {
            if (obs.getObsType() == ObstacleType.SHIP &&
                    !((Ship) obs).isDestroyed()) {
                return false;
            }
        }
        return true;
    }

    public boolean shipDead(Position pos)
    {
        if (_posObstacle.get(pos).getObsType() == ObstacleType.SHIP && !((Ship)_posObstacle.get(pos)).isDestroyed()) {
            return false;
        }
        return true;
    }

    public int getLength()
    {
        return _length;
    }
    public int getWidth()
    {
        return _width;
    }
    public Direction getDirectionByInt(int i)
    {
        switch (i)
        {
            case 1 -> {
                return Direction.EAST;
            }
            case 2 -> {
                return Direction.SOUTH;
            }
            case 3 -> {
                return Direction.WEST;
            }
            default -> {
                return Direction.NORTH;
            }
        }
    }
    public boolean haveAllSubMarinDestroy()
    {
        for (Obstacle obs : _posObstacle.values()) {
            if (obs.getObsType() == ObstacleType.SHIP &&
                    ((Ship) obs).getShipType() == ShipType.SUBMARINE &&
                    !((Ship) obs).isDestroyed()) {

                return false;
            }
        }
        return true;
    }
}
