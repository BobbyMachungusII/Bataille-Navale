package navalBattle.view;

import navalBattle.controller.GameControllerClassic;

import javax.swing.*;

public class GamePanel extends JPanel {
    public GamePanel(GameControllerClassic gc, NavalBattleMainView mainFrame)
    {
        this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        ToolPanel tp = new ToolPanel(gc);
        GridHumanObserverPanel ghp = new GridHumanObserverPanel(gc);
        GridComputerObserverPanel gcp = new GridComputerObserverPanel(gc,mainFrame);

        this.add(tp);
        this.add(ghp);
        this.add(gcp);
    }
}
