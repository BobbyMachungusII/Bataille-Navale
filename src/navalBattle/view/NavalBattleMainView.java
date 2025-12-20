package navalBattle.view;

import navalBattle.controller.GameControllerClassic;

import javax.swing.*;
import java.awt.*;

public class NavalBattleMainView extends JFrame {
    private CardLayout layout;
    private JPanel root;
    private GameControllerClassic _gc;

    public NavalBattleMainView(GameControllerClassic gc) {
        this.setPreferredSize(new Dimension( 400, 400));
        _gc = gc;
        layout = new CardLayout();
        root = new JPanel(layout);

        root.add(new MainMenuPanel(this), "MAIN");

        setContentPane(root);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    public void showGame() {
        root.add(new GamePanel(_gc,this), "GAME");
        layout.show(root, "GAME");
    }
    public void showConfig()
    {
        root.add(new ConfigPanel(_gc, this), "CONFIG");
        layout.show(root,"CONFIG");
    }
    public void showEnd()
    {
        int winner = _gc.whoWin();
        root.add(new EndPanel(winner, this),"END");
        layout.show(root,"END");
    }
    public void closeApp() {
        dispose();
    }
}
