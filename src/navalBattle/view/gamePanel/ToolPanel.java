package navalBattle.view.gamePanel;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.players.HumanObserver;
import navalBattle.model.tools.*;

import javax.swing.*;
import java.awt.*;

public class ToolPanel extends JPanel implements HumanObserver {

    private final JLabel _lBomb;
    private final JLabel _lSonar;

    private final JRadioButton _bTorpedo;
    private final JRadioButton _bBomb;
    private final JRadioButton _bSonar;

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
        _bTorpedo = createRadio("Torpille");
        _bBomb = createRadio("Bombe");
        _bSonar = createRadio("Sonar");

        _bTorpedo.addActionListener(e -> gc.playerSetTool(new Torpedo()));
        _bBomb.addActionListener(e -> gc.playerSetTool(new Bomb()));
        _bSonar.addActionListener(e -> gc.playerSetTool(new Sonar()));

        ButtonGroup group = new ButtonGroup();
        group.add(_bTorpedo);
        group.add(_bBomb);
        group.add(_bSonar);

        // Labels quantité
        JLabel lTorpedo = createLabel("∞");
        _lBomb = createLabel();
        _lSonar = createLabel();

        // Initialisation
        updateTool(ToolType.BOMB,  gc.getNbTool(1, ToolType.BOMB));
        updateTool(ToolType.SONAR, gc.getNbTool(1, ToolType.SONAR));

        // Ajout au panel
        add(_bTorpedo); add(lTorpedo);
        add(_bBomb);    add(_lBomb);
        add(_bSonar);   add(_lSonar);

        _bTorpedo.doClick();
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
                _lBomb.setText("x " + value);
                _bBomb.setEnabled(value > 0);
            }
            case SONAR -> {
                _lSonar.setText("x " + value);
                _bSonar.setEnabled(value > 0);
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
            _bTorpedo.setSelected(true);
            _bTorpedo.doClick();
        }
    }
}
