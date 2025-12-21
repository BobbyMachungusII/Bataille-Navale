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

    private CardLayout layout;
    private JPanel root;
    private GameControllerClassic _gc;

    public NavalBattleMainView(GameControllerClassic gc) {

        _gc = gc;

        setTitle("Naval Battle");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ✅ taille minimale cohérente avec TES panels
        setMinimumSize(new Dimension(1000, 600));

        layout = new CardLayout();
        root = new JPanel(layout);

        root.add(new MainMenuPanel(this), "MAIN");
        setContentPane(root);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void showGame() {
        root.add(new GamePanel(_gc, this), "GAME");
        layout.show(root, "GAME");
        pack();
    }

    public void showConfig() {
        root.add(new ConfigPanel(_gc, this), "CONFIG");
        layout.show(root, "CONFIG");
        pack();
    }

    public void showEnd() {
        int winner = _gc.whoWin();
        root.add(new EndPanel(winner, this), "END");
        layout.show(root, "END");
        pack();
    }
    public  void showShipPlacement(int gridSize)
    {
        root.add(new ShipPlacementPanel(_gc, this,gridSize), "PLACEMENT");
        layout.show(root, "PLACEMENT");
        pack();
    }

    public void closeApp() {
        dispose();
    }
}
