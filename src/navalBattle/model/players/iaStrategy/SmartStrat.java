package navalBattle.model.players.iaStrategy;

import navalBattle.model.Position;
import navalBattle.model.tools.TargetReturn;
import navalBattle.model.tools.TargetType;

import java.util.ArrayList;
import java.util.Random;

public class SmartStrat implements IaStrategy {

    /* -------------------- Variables -------------------- */

    private final ArrayList<Position> _available = new ArrayList<>();
    private final ArrayList<Position> _poi = new ArrayList<>();
    private final ArrayList<Position> _bato = new ArrayList<>();

    private final Random _rand = new Random();

    private Position _lastTarget = null;
    private Position _firstSuccess = null;

    private boolean _searchVertical = false;
    private int _direction = 1;
    private boolean _switchedDir = false;

    private final int _gridLength;
    private final int _gridWidth;

    /* -------------------- Constructor -------------------- */

    public SmartStrat(int gridLength, int gridWidth) {
        this._gridLength = gridLength;
        this._gridWidth = gridWidth;

        for (int x = 1; x <= gridLength; x++) {
            for (int y = 1; y <= gridWidth; y++) {
                _available.add(new Position(x, y));
            }
        }
    }

    /* -------------------- TARGET SELECTION -------------------- */

    @Override
    public Position getTarget() {

        if (_available.isEmpty()) {
            throw new IllegalStateException("IA bloquée : plus aucune case disponible");
        }

        // 1️⃣ Recherche de bateau en cours
        if (!_bato.isEmpty()) {
            Position p = findNextBoatTarget();
            if (p != null) return p;
            _bato.clear(); // fallback si bloqué
        }

        // 2️⃣ Points d'intérêt
        if (!_poi.isEmpty()) {
            _lastTarget = _poi.remove(0);
            return _lastTarget;
        }

        // 3️⃣ Tir aléatoire
        _lastTarget = _available.get(_rand.nextInt(_available.size()));
        return _lastTarget;
    }

    /* -------------------- BOAT SEARCH -------------------- */

    private Position findNextBoatTarget() {

        Position base = _bato.get(_bato.size() - 1);
        Position candidate = new Position(base.getX(), base.getY());

        for (int i = 0; i < Math.max(_gridLength, _gridWidth); i++) {

            if (_searchVertical) {
                candidate.addY(_direction);
            } else {
                candidate.addX(_direction);
            }

            if (_available.contains(candidate)) {
                _lastTarget = candidate;
                return candidate;
            }

            if (!isInGrid(candidate)) break;
        }

        return null;
    }

    /* -------------------- UPDATE AFTER HIT -------------------- */

    @Override
    public void update(TargetReturn tr) {

        if (tr.getReturnVal() < 0 || _lastTarget == null) return;

        if (tr.getType() == TargetType.SHOOT) {

            if (!_bato.isEmpty()) {
                processBato(tr);
            } else if (!_poi.isEmpty()) {
                processPoi(tr);
            } else {
                processRandom(tr);
            }
        }

        _available.remove(_lastTarget);
    }

    /* -------------------- PROCESS METHODS -------------------- */

    private void processRandom(TargetReturn tr) {
        if (tr.getReturnVal() > 0) {
            _firstSuccess = _lastTarget;
            addPoiAround(_lastTarget);
        }
    }

    private void processPoi(TargetReturn tr) {
        if (tr.getReturnVal() > 0) {
            _bato.add(_firstSuccess);
            _bato.add(_lastTarget);
            determineDirection();
        }
    }

    private void processBato(TargetReturn tr) {

        if (tr.getReturnVal() > 0) {
            _bato.add(_lastTarget);
        } else {
            if (_switchedDir) {
                _searchVertical = !_searchVertical;
                _direction = 1;
                _switchedDir = false;
            } else {
                _direction *= -1;
                _switchedDir = true;
            }
        }

        if (tr.isSunk()) {
            resetBoatSearch();
        }
    }

    /* -------------------- POI MANAGEMENT -------------------- */

    private void addPoiAround(Position p) {
        addPoiIfValid(new Position(p.getX() + 1, p.getY()));
        addPoiIfValid(new Position(p.getX() - 1, p.getY()));
        addPoiIfValid(new Position(p.getX(), p.getY() + 1));
        addPoiIfValid(new Position(p.getX(), p.getY() - 1));
    }

    private void addPoiIfValid(Position p) {
        if (isInGrid(p) && _available.contains(p) && !_poi.contains(p)) {
            _poi.add(p);
        }
    }

    /* -------------------- DIRECTION DETECTION -------------------- */

    private void determineDirection() {

        Position a = _bato.get(0);
        Position b = _bato.get(1);

        if (a.getX() != b.getX()) {
            _searchVertical = false;
            _direction = (b.getX() > a.getX()) ? 1 : -1;
        } else {
            _searchVertical = true;
            _direction = (b.getY() > a.getY()) ? 1 : -1;
        }
    }

    /* -------------------- UTILITIES -------------------- */

    private boolean isInGrid(Position p) {
        return p.getX() >= 1 && p.getX() <= _gridLength
                && p.getY() >= 1 && p.getY() <= _gridWidth;
    }

    private void resetBoatSearch() {
        _bato.clear();
        _poi.clear();
        _direction = 1;
        _switchedDir = false;
    }
}
