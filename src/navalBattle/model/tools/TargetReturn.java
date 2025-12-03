package navalBattle.model.tools;

import java.lang.annotation.Target;

public class ShootReturn {
    private int _returnVal ;
    private TargetType _type ;

    public ShootReturn(int returnVal, TargetType type) {
        this._returnVal = returnVal;
        this._type = type;
    }
}
