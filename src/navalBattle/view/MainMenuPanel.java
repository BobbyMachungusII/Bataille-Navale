package navalBattle.view;

import javax.swing.*;
import java.awt.*;

public class MainMenuPanel extends JPanel {
    public MainMenuPanel(NavalBattleMainView mainFrame)
    {
        this.setPreferredSize(new Dimension( 40, 40));
        JButton start = new JButton("Start");
        start.addActionListener(e->mainFrame.showConfig());
        this.add(start);
    }
}
