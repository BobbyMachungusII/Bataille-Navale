package navalBattle.view;

import navalBattle.controller.GameControllerClassic;

import javax.swing.*;
import java.awt.*;

public class NavalBattleMainView extends JFrame {
    private CardLayout layout;
    private JPanel root;

    public NavalBattleMainView(GameControllerClassic gc) {

        layout = new CardLayout();
        root = new JPanel(layout);

        root.add(new ConfigPanel(gc, this), "CONFIG");
        //root.add(new GamePanel(gc), "GAME");

        setContentPane(root);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    public void showGame() {
        layout.show(root, "GAME");
    }
}
