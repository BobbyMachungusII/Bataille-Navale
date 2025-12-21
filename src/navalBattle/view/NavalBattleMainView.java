package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.view.configPanel.ConfigPanel;
import navalBattle.view.configPanel.ShipPlacementPanel;
import navalBattle.view.gamePanel.GamePanel;
import navalBattle.view.menuPanel.EndPanel;
import navalBattle.view.menuPanel.MainMenuPanel;

import javax.swing.*;
import java.awt.*;

public class NavalBattleMainView extends JFrame {

    private final CardLayout _layout;
    private final JPanel _root;
    private final GameControllerClassic _gc;

    public NavalBattleMainView(GameControllerClassic gc) {

        _gc = gc;

        setTitle("Naval Battle");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ✅ taille minimale cohérente avec TES panels
        setMinimumSize(new Dimension(1000, 600));

        _layout = new CardLayout();
        _root = new JPanel(_layout);

        _root.add(new MainMenuPanel(this), "MAIN");
        setContentPane(_root);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void showGame() {
        _root.add(new GamePanel(_gc, this), "GAME");
        _layout.show(_root, "GAME");
        pack();
    }

    public void showConfig() {
        _root.add(new ConfigPanel(_gc, this), "CONFIG");
        _layout.show(_root, "CONFIG");
        pack();
    }

    public void showEnd() {
        int winner = _gc.whoWin();
        _root.add(new EndPanel(winner, this), "END");
        _layout.show(_root, "END");
        pack();
    }
    public  void showShipPlacement(int gridSize)
    {
        _root.add(new ShipPlacementPanel(_gc, this,gridSize), "PLACEMENT");
        _layout.show(_root, "PLACEMENT");
        pack();
    }

    public void closeApp() {
        dispose();
    }
}
