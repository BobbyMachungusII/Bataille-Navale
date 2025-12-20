package navalBattle.model.tools;

public class TargetReturn {
    private int _returnVal ;
    private TargetType _type ;
    private boolean _sunk = false;

    public TargetReturn(TargetType type) {
        this._type = type;
    }

    public void setReturnVal(int val) {
        this._returnVal = val;
    }

    public void incrementReturnVal() {
        this._returnVal += 1;
    }

    public int getReturnVal() {
        return this._returnVal;
    }

    public TargetType getType() {
        return this._type;
    }

    public boolean isSunk(){
        return this._sunk;
    }

    public void setSunk(boolean sunk)
    {
        this._sunk = sunk;
    }
}
