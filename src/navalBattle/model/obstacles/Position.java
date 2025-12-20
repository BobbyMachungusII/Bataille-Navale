package navalBattle.model.obstacles;

import java.util.Random;

public class Position {
    private int _x;
    private  int _y;
    public Position(int x, int y)
    {
        this._x = x;
        this._y = y;
    }
    public boolean isSame(Position pos)
    {
        return this._x == pos._x && this._y == pos._y;
    }
    public int getX()
    {
        return this._x;
    }
    public int getY()
    {
        return this._y;
    }
    public static Position getRandPos(int maxX, int maxY)
    {
        Random r = new Random();
        return new Position(r.nextInt(maxX), r.nextInt(maxY));
    }
}
