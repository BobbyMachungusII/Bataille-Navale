package navalBattle.model.tools;

public class TargetReturn {
    private int _returnVal ;
    private TargetType _type ;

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

    /*

    _type = SHOOT :

        _returnVal :
        -1 - ERR
        0 - Raté
        n - Nombre de touches

    _type = SEARCH :

        _returnVal :
        -1 - ERR
        0 - Rien
        n - Nbr de bateaux trouvé

     */
}
