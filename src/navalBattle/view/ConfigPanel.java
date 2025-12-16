package navalBattle.view;

import javax.swing.*;

public class ConfigPanel extends JPanel {
    public ConfigPanel()
    {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel lSize = new JLabel("Choisir la taille (entre 6 et 10) :");
        JTextArea areaSize = new JTextArea();
        JCheckBox island = new JCheckBox("mode île");
        JCheckBox islandSize = new JCheckBox("île proportioner");
        islandSize.setEnabled(false);
        JCheckBox iaMode = new JCheckBox("IA Intelligent");
        island.addActionListener(e->islandSize.setEnabled(island.isEnabled()));

        JButton end = new JButton("Continue");
        end.addActionListener(e->{
            gc.setUpGame(areaSize.getRows(),island.isEnabled(),islandSize.isEnabled(),iaMode.isEnabled());
        });
    }
}
