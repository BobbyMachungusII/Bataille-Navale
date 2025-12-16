package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.players.HumanObserver;
import navalBattle.model.tools.ToolType;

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

        this.setLayout(new GridLayout(3, 2, 5, 5));

        // Boutons
        bTorpedo = new JRadioButton("Torpille");
        bBomb    = new JRadioButton("Bombe");
        bSonar   = new JRadioButton("Sonar");

        bTorpedo.addActionListener(e -> gc.playerSetTool(ToolType.TORPEDO));
        bBomb.addActionListener(e -> gc.playerSetTool(ToolType.BOMB));
        bSonar.addActionListener(e -> gc.playerSetTool(ToolType.SONAR));

        ButtonGroup group = new ButtonGroup();
        group.add(bTorpedo);
        group.add(bBomb);
        group.add(bSonar);

        // Labels
        lTorpedo = new JLabel();
        lBomb    = new JLabel();
        lSonar   = new JLabel();

        // Initialisation
        updateTool(ToolType.TORPEDO, gc.getNbTool(1, ToolType.TORPEDO));
        updateTool(ToolType.BOMB,    gc.getNbTool(1, ToolType.BOMB));
        updateTool(ToolType.SONAR,   gc.getNbTool(1, ToolType.SONAR));

        // Ajout au panel
        this.add(bTorpedo);
        this.add(lTorpedo);

        this.add(bBomb);
        this.add(lBomb);

        this.add(bSonar);
        this.add(lSonar);
    }

    private void updateTool(ToolType tool, int value) {
        switch (tool) {
            case TORPEDO -> {
                lTorpedo.setText("x " + value);
                bTorpedo.setEnabled(value > 0);
            }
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
}
