package navalBattle.view;

import navalBattle.controller.GameControllerClassic;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    public GamePanel(GameControllerClassic gc, NavalBattleMainView mainFrame)
    {
        this.setPreferredSize(new Dimension( 1000, 1000));
        this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        ToolPanel tp = new ToolPanel(gc);
        GridHumanObserverPanel ghp = new GridHumanObserverPanel(gc);
        GridComputerObserverPanel gcp = new GridComputerObserverPanel(gc,mainFrame);

        this.add(tp);
        this.add(ghp);
        this.add(gcp);
    }
}
