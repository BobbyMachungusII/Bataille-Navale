package navalBattle.model.players.iaStrategy;

import navalBattle.model.obstacles.Position;
import navalBattle.model.tools.TargetReturn;
import navalBattle.model.tools.TargetType;

import java.util.ArrayList;
import java.util.Random;

public class SmartStrat implements IaStrategy{

    /*  -------------------- Defining of Variables -------------------- */


    /*  ---------- Position Arrays ---------- */
    // Available positions in the grid
    private ArrayList<Position> _available = new ArrayList<Position>();
    // Points of interest for the computer
    private ArrayList<Position> _poi = new ArrayList<Position>();
    // Located boat positions
    private ArrayList<Position> _bato = new ArrayList<Position>();


    /*  ---------- Other ---------- */
    // Random integer generator
    private Random rand = new Random();
    // Last targeted position
    private Position _lastTarget;
    // Position of the last succesful hit
    private Position _lastSuccess;
    // Whether the boat is vertical (or horizontal)
    private boolean _searchVertical;
    // Whether the next hit should go in the other direction (for shooting boats)
    private boolean _switchDir = false;


    /*  -------------------- Defining of Fonctions -------------------- */


    /*  ---------- Constructor ---------- */
    public SmartStrat(int gridLenth, int gridWidth){
        for (int i = 1; i < gridLenth; i++){
            for(int j = 1; j < gridWidth; j++){
                _available.add(new Position(i, j));
            }
        }
    }

    /*  ---------- Obtain the next hit target ---------- */
    public Position getTarget() {
        System.out.println("Searching for position");
        // Look for Boats first
        if (!this._bato.isEmpty()) {
            // If the boat is vertical
            System.out.println("Picking Boat");
            if (this._searchVertical)
            {
                System.out.println("Vertical Search");
                // Determine next position
                if (this._switchDir)
                    this._lastTarget = new  Position(this._bato.getLast().getX(), this._bato.getLast().getY() + 1);
                this._lastTarget = new Position(this._bato.getLast().getX(), this._bato.getLast().getY() - 1);
            }

            else
            {
                System.out.println("Horizontal Search");
                // Determine next position
                if (this._switchDir)
                    this._lastTarget = new Position(this._bato.getLast().getX() + 1, this._bato.getLast().getY());
                this._lastTarget = new Position(this._bato.getLast().getX() - 1, this._bato.getLast().getY());
            }

            System.out.println("X = " + _lastTarget.getX());
            System.out.println("Y = " + _lastTarget.getY());
            return this._lastTarget;
        }
        System.out.println("No found boats");
        // Search POI second
        if (!this._poi.isEmpty())
        {
            System.out.println("Picking POI");
            System.out.println(_poi.size());
            this._lastTarget = this._poi.getFirst();

            System.out.println("X = " + _lastTarget.getX());
            System.out.println("Y = " + _lastTarget.getY());
            return this._lastTarget;
        }
        System.out.println("No Points of Interest");

        // Pick randomly instead
        int i =  rand.nextInt(_available.size());
        System.out.println("Picking Random Position");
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

        _lastSuccess = target;
    }

    /*  ---------- Procedure for POI ---------- */
    public void batoProc(TargetReturn tr)
    {
        // If the shot landed
        if (tr.getReturnVal() > 0)
        {
            _bato.add(_lastTarget);
        }
        // If the shot missed
        else
        {
            // Search in the other direction from the beginning
            _bato.add(_bato.getFirst());
            this._switchDir = true;
        }

        // If the boat is sunk
        if (tr.isSunk())
        {
            // Reset
            _bato.clear();
            this._switchDir = false;
        }
    }

    /*  ---------- Procedure for POI ---------- */
    public void poiProc(TargetReturn tr)
    {
        // If the shot landed
        if (tr.getReturnVal() > 0)
        {
            _poi.clear();
            // If there is more boat (length > 2)
            if (!tr.isSunk())
            {
                _bato.add(_lastSuccess);
                _bato.add(_lastTarget);
                determineDir();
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
            System.out.println("Shot landed, POI generation");
            poiAdd(_lastTarget);
        }
    }

    /*  ---------- Determine the direction for Boat Searching ---------- */
    public void determineDir()
    {
        // If the found boat positons aren't on the same X coordinate
        if (_bato.get(0).getX() != _bato.get(1).getX())
        {
            // Search along the X
            this._searchVertical = false;
        }
        else
        {
            // Search along the Y
            this._searchVertical = true;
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