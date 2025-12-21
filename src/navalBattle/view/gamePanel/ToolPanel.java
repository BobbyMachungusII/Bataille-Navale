package navalBattle.view.gamePanel;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.players.HumanObserver;
import navalBattle.model.tools.*;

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

        setPreferredSize(new Dimension(180, 180));
        setLayout(new GridLayout(3, 2, 8, 8));
        setBackground(new Color(20, 20, 20));
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Armes",
                0, 0,
                new Font("Arial", Font.BOLD, 14),
                Color.WHITE
        ));

        // Boutons radio stylés
        bTorpedo = createRadio("Torpille");
        bBomb    = createRadio("Bombe");
        bSonar   = createRadio("Sonar");

        bTorpedo.addActionListener(e -> gc.playerSetTool(new Torpedo()));
        bBomb.addActionListener(e -> gc.playerSetTool(new Bomb()));
        bSonar.addActionListener(e -> gc.playerSetTool(new Sonar()));

        ButtonGroup group = new ButtonGroup();
        group.add(bTorpedo);
        group.add(bBomb);
        group.add(bSonar);

        // Labels quantité
        lTorpedo = createLabel("∞");
        lBomb    = createLabel();
        lSonar   = createLabel();

        // Initialisation
        updateTool(ToolType.BOMB,  gc.getNbTool(1, ToolType.BOMB));
        updateTool(ToolType.SONAR, gc.getNbTool(1, ToolType.SONAR));

        // Ajout au panel
        add(bTorpedo); add(lTorpedo);
        add(bBomb);    add(lBomb);
        add(bSonar);   add(lSonar);

        bTorpedo.doClick();
    }

    /* ---------- STYLE ---------- */

    private JRadioButton createRadio(String text) {
        JRadioButton b = new JRadioButton(text);
        b.setForeground(Color.WHITE);
        b.setBackground(new Color(30, 30, 30));
        b.setFocusPainted(false);
        b.setFont(new Font("Arial", Font.BOLD, 12));
        return b;
    }

    private JLabel createLabel() {
        return createLabel("x 0");
    }

    private JLabel createLabel(String txt) {
        JLabel l = new JLabel(txt, SwingConstants.RIGHT);
        l.setForeground(Color.LIGHT_GRAY);
        l.setFont(new Font("Arial", Font.PLAIN, 12));
        return l;
    }

    /* ---------- LOGIQUE ---------- */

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
        repaint();
    }

    @Override
    public void notifyAddTool(ToolType tool, int newValue) {
        updateTool(tool, newValue);
    }

    @Override
    public void notifyDecrement(ToolType oldToolSelected, int newValue, ToolType newToolSelected) {
        updateTool(oldToolSelected, newValue);

        if (oldToolSelected != newToolSelected) {
            bTorpedo.setSelected(true);
            bTorpedo.doClick();
        }
    }
}
