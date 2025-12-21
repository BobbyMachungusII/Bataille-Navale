package navalBattle.model.obstacles;

import java.util.Objects;
import java.util.Random;

public class Position {
    private int _x;
    private int _y;

    public Position(int x, int y) {
        this._x = x;
        this._y = y;
    }

    public boolean isSame(Position pos) {
        return this._x == pos._x && this._y == pos._y;
    }

    public int getX() {
        return this._x;
    }

    public int getY() {
        return this._y;
    }

    public static Position getRandPos(int maxX, int maxY) {
        Random r = new Random();
        return new Position(
                r.nextInt(maxX) + 1,
                r.nextInt(maxY) + 1
        );
    }

    public void addX(int i)
    {
        this._x += i;
    }

    public void addY(int i)
    {
        this._y += i;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position p)) return false;
        return _x == p._x && _y == p._y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(_x, _y);
    }
}