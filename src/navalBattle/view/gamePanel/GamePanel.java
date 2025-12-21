package navalBattle.view.gamePanel;

import navalBattle.controller.GameControllerClassic;
import navalBattle.view.NavalBattleMainView;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    public GamePanel(GameControllerClassic gc, NavalBattleMainView mainFrame) {
        // Layout horizontal
        this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        this.setBackground(new Color(20, 20, 20));

        // Panel d'infos du joueur (HUD)
        PlayerInfoPanel infoPanel = new PlayerInfoPanel(gc);

        // Panel des outils
        ToolPanel tp = new ToolPanel(gc);

        // Grilles
        GridHumanObserverPanel ghp = new GridHumanObserverPanel(gc);
        GridComputerObserverPanel gcp = new GridComputerObserverPanel(gc, mainFrame);

        // Encapsuler grilles dans un panel vertical pour les aligner
        JPanel gridsPanel = new JPanel();
        gridsPanel.setLayout(new BoxLayout(gridsPanel, BoxLayout.Y_AXIS));
        gridsPanel.setBackground(new Color(20, 20, 20));
        gridsPanel.add(ghp);
        gridsPanel.add(Box.createVerticalStrut(20));
        gridsPanel.add(gcp);

        // Ajout des panels
        this.add(Box.createHorizontalStrut(10));
        this.add(infoPanel);
        this.add(Box.createHorizontalStrut(10));
        this.add(tp);
        this.add(Box.createHorizontalStrut(10));
        this.add(gridsPanel);
        this.add(Box.createHorizontalStrut(10));
    }
}
