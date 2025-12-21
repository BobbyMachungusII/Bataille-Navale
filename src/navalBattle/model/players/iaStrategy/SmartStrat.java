package navalBattle.model.players.iaStrategy;

import navalBattle.model.Position;
import navalBattle.model.tools.TargetReturn;
import navalBattle.model.tools.TargetType;

import java.util.ArrayList;
import java.util.Random;

public class SmartStrat implements IaStrategy{

    /*  -------------------- Variables -------------------- */


    /*  ---------- Position Arrays ---------- */
    // Available positions in the grid
    private ArrayList<Position> _available = new ArrayList<Position>();
    // Points of interest for the computer (Where the next boat position might be)
    private ArrayList<Position> _poi = new ArrayList<Position>();
    // Located boat positions
    private ArrayList<Position> _bato = new ArrayList<Position>();


    /*  ---------- Other ---------- */
    // Random integer generator
    private Random rand = new Random();
    // Last targeted position
    private Position _lastTarget;
    // Position of the first succesful hit
    private Position _firstSuccess;
    // Whether to search for the boat vertically
    private boolean _searchVertical;
    // Direction of the search (+ or -)
    private int _direction = 1;
    // Whether the direction has been switched
    private boolean _switchedDir = false;


    /*  -------------------- Functions -------------------- */


    /*  ---------- Constructor ---------- */
    public SmartStrat(int gridLenth, int gridWidth){
        for (int i = 1; i < gridLenth + 1; i++){
            for(int j = 1; j < gridWidth + 1; j++){
                _available.add(new Position(i, j));
            }
        }
    }

    /*  ---------- Obtain the next hit target ---------- */
    public Position getTarget() {
        // Look for Boats first
        if (!this._bato.isEmpty()) {
            // If the boat is vertical
            System.out.println("Bato : " + this._bato.size());
            this._lastTarget = new  Position(this._bato.getLast().getX(), this._bato.getLast().getY());
            if (this._searchVertical)
            {
                System.out.println("V" + this._direction);
                while (!this._available.contains(this._lastTarget))
                {
                    this._lastTarget.addY(_direction);
                }
                // Determine the next position
            }

            // If the boat is Horizontal
            else
            {
                System.out.println("H" + this._direction);
                while (!this._available.contains(this._lastTarget))
                {
                    this._lastTarget.addX(_direction);
                }
                // Determine the next position
            }

            System.out.println("X = " + _lastTarget.getX());
            System.out.println("Y = " + _lastTarget.getY());
            return this._lastTarget;
        }
        // Search POI second
        if (!this._poi.isEmpty())
        {
            System.out.println("Poi : " + this._poi.size());
            System.out.println(_poi.size());
            this._lastTarget = this._poi.getFirst();

            System.out.println("X = " + _lastTarget.getX());
            System.out.println("Y = " + _lastTarget.getY());
            return this._lastTarget;
        }

        // Pick randomly instead
        System.out.println("Rand");
        int i =  rand.nextInt(_available.size());
        this._lastTarget = _available.get(i);

        System.out.println("X = " + _lastTarget.getX());
        System.out.println("Y = " + _lastTarget.getY());
        return this._lastTarget;
    }


    /*  ---------- Add Point of Interest ---------- */
    public void poiAdd(Position target)
    {
        this._poi.add(new Position(_lastTarget.getX()+1, _lastTarget.getY()));
        this._poi.add(new Position(_lastTarget.getX()-1, _lastTarget.getY()));
        this._poi.add(new Position(_lastTarget.getX(), _lastTarget.getY()+1));
        this._poi.add(new Position(_lastTarget.getX(), _lastTarget.getY()-1));

        ArrayList<Position> unavailable = new ArrayList<Position>();
        for (Position pos: this._poi)
            if (!this._available.contains(pos))
                unavailable.add(pos);
        for (Position pos: unavailable)
            _poi.remove(pos);

        _firstSuccess = target;
    }

    /*  ---------- Procedure for BATO (Boat Tracking) ---------- */
    public void batoProc(TargetReturn tr)
    {
        // If the shot landed
        if (tr.getReturnVal() > 0)
        {
            // FIX: Check if we've already hit this position before adding it to _bato
            // This detects when we've looped back to an adjacent boat
            if (_bato.contains(_lastTarget))
            {
                System.out.println("LOOP DETECTED: Hit position already in _bato - adjacent boat found!");
                // We've encountered an adjacent boat - reset and start tracking the new boat
                _bato.clear();
                _poi.clear();
                this._direction = 1;
                this._switchedDir = false;
                // Investigate the new boat
                poiAdd(_lastTarget);
                return;
            }

            Position pos = new Position(_lastTarget.getX(), _lastTarget.getY());
            if (this._searchVertical)
            {
                pos.addY(this._direction);
                while (this._bato.contains(pos))
                {
                    pos.addY(this._direction);
                }
            }
            else
            {
                pos.addX(this._direction);
                while (this._bato.contains(pos))
                {
                    pos.addX(this._direction);
                }
            }
            if (!this._available.contains(pos))
            {
                // If the direction has already switched
                if (this._switchedDir)
                {
                    this._searchVertical = !this._searchVertical;
                    _bato.add(_firstSuccess);
                    this._switchedDir = false;
                }
                else
                {
                    // Search in the other direction from the beginning
                    _bato.add(_firstSuccess);
                    if (this._direction == 1) this._direction = -1;
                    else this._direction = 1;
                    this._switchedDir = true;
                }

            }
            // If the boat is sunk
            if (tr.isSunk())
            {
                System.out.println("BOAT SUNK: Resetting tracking");
                // Reset
                _bato.clear();
                _poi.clear();
                this._direction = 1;
                this._switchedDir = false;
            }
        }
        // If the shot missed
        else
        {
            // If the direction has already switched
            if (this._switchedDir)
            {
                this._searchVertical = !this._searchVertical;
                _bato.add(_firstSuccess);
                this._switchedDir = false;
            }
            else
            {
                // Search in the other direction from the beginning
                _bato.add(_firstSuccess);
                if (this._direction == 1) this._direction = -1;
                else this._direction = 1;
                this._switchedDir = true;
            }
        }
    }

    /*  ---------- Procedure for POI ---------- */
    public void poiProc(TargetReturn tr)
    {
        // If the shot landed
        if (tr.getReturnVal() > 0)
        {
            // If there is more boat (length > 2)
            if (!tr.isSunk())
            {
                _bato.add(_firstSuccess);
                _bato.add(_lastTarget);
                determineDir();
            }
            // FIX: If boat sunk immediately (length 1), reset properly
            else
            {
                System.out.println("BOAT SUNK in POI: Small boat destroyed");
                _poi.clear();
            }
        }
        _poi.remove(_lastTarget);
    }

    /*  ---------- Procedure for Random Shots ---------- */
    public void randProc(TargetReturn tr)
    {
        // If the shot landed
        if (tr.getReturnVal() > 0)
        {
            // FIX: If boat sunk immediately (small boat), don't add POI
            if (!tr.isSunk())
            {
                poiAdd(_lastTarget);
            }
            else
            {
                System.out.println("BOAT SUNK in RAND: Small boat destroyed immediately");
            }
        }
    }

    /*  ---------- Determine the direction for Boat Searching ---------- */
    public void determineDir()
    {
        // If the found boat positons aren't on the same X coordinate
        if (_bato.get(0).getX() > _bato.get(1).getX())
        {
            // Search along the X towards the left
            this._searchVertical = false;
            this._direction = -1;
        }
        if (_bato.get(0).getX() < _bato.get(1).getX())
        {
            // Search along the X towards the Right
            this._searchVertical = false;
            this._direction = 1;
        }
        if (_bato.get(0).getY() > _bato.get(1).getY())
        {
            // Search along the Y towards the left
            this._searchVertical = true;
            this._direction = -1;
        }
        if (_bato.get(0).getY() < _bato.get(1).getY())
        {
            // Search along the Y towards the Right
            this._searchVertical = true;
            this._direction = 1;
        }
    }

    /*  ---------- Updating the Arrays ---------- */
    public void update(TargetReturn tr)
    {
        // Error detection (Simply ends the func for now)
        if (tr.getReturnVal() < 0)
        {
            return;
        }

        // Procedure for SHOOT (Torpedo, Bomb)
        if (tr.getType() == TargetType.SHOOT)
        {
            // Priorité pour les bateaux
            if (!_bato.isEmpty())
            {
                batoProc(tr);
            }
            else
            {
                if (!_poi.isEmpty())
                {
                    poiProc(tr);
                }
                else
                {
                    randProc(tr);
                }
            }
        }

        // Target becomes no longer available
        _available.remove(_lastTarget);
    }
}