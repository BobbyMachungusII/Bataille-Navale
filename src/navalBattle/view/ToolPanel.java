package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.players.HumanObserver;
import navalBattle.model.tools.Bomb;
import navalBattle.model.tools.Sonar;
import navalBattle.model.tools.ToolType;
import navalBattle.model.tools.Torpedo;

import javax.swing.*;
import java.awt.*;

public class ToolPanel extends JPanel implements HumanObserver {

    private JLabel lTorpedo;
    private JLabel lBomb;
    private JLabel lSonar;

    private JRadioButton bTorpedo;
    private JRadioButton bBomb;
    private JRadioButton bSonar;

    public ToolPanel(GameControllerClassic gc) {
        gc.addHumanObserver(this);
        this.setPreferredSize(new Dimension( 100, 200));
        this.setLayout(new GridLayout(3, 2, 5, 5));

        // Boutons
        bTorpedo = new JRadioButton("Torpille");
        bBomb    = new JRadioButton("Bombe");
        bSonar   = new JRadioButton("Sonar");

        bTorpedo.addActionListener(e -> gc.playerSetTool(new Torpedo()));
        bBomb.addActionListener(e -> gc.playerSetTool(new Bomb()));
        bSonar.addActionListener(e -> gc.playerSetTool(new Sonar()));

        ButtonGroup group = new ButtonGroup();
        group.add(bTorpedo);
        group.add(bBomb);
        group.add(bSonar);

        // Labels
        lTorpedo = new JLabel();
        lBomb    = new JLabel();
        lSonar   = new JLabel();

        // Initialisation
        lTorpedo.setText("∞");
        bTorpedo.setEnabled(true);
        updateTool(ToolType.BOMB,    gc.getNbTool(1, ToolType.BOMB));
        updateTool(ToolType.SONAR,   gc.getNbTool(1, ToolType.SONAR));

        // Ajout au panel
        this.add(bTorpedo);
        this.add(lTorpedo);

        this.add(bBomb);
        this.add(lBomb);

        this.add(bSonar);
        this.add(lSonar);

        bTorpedo.doClick();
    }

    private void updateTool(ToolType tool, int value) {
        switch (tool) {
            case BOMB -> {
                lBomb.setText("x " + value);
                bBomb.setEnabled(value > 0);
            }
            case SONAR -> {
                lSonar.setText("x " + value);
                bSonar.setEnabled(value > 0);
            }
        }
    }
    @Override
    public void notifyAddTool(ToolType tool, int newValue) {
        updateTool(tool, newValue);
    }

    @Override
    public void notifyDecrement(ToolType oldToolSelected, int newValue, ToolType newToolSelected) {
        updateTool(oldToolSelected, newValue);
        if(oldToolSelected != newToolSelected)
        {
            bTorpedo.setSelected(true);
            bTorpedo.doClick();
        }
    }
}
