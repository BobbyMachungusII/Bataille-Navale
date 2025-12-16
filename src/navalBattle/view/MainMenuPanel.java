package navalBattle.view;

import javax.swing.*;

public class MainMenuPanel extends JPanel {
    public MainMenuPanel(NavalBattleMainView mainFrame)
    {
        JButton start = new JButton("Start");
        start.addActionListener(e->mainFrame.showConfig());
        this.add(start);
    }
}
