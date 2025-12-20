import navalBattle.controller.GameControllerClassic;
import navalBattle.view.NavalBattleMainView;

public class Main {
    public static void main(String[] args) {
        GameControllerClassic gc = new GameControllerClassic();
        NavalBattleMainView nBMV = new NavalBattleMainView(gc);
    }
}
