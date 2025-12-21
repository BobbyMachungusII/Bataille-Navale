package navalBattle.view.gamePanel;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.obstacles.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.grid.GridObserver;

import javax.swing.*;
import java.awt.*;

public class PlayerInfoPanel extends JPanel implements GridObserver {

    private final JLabel _lastHitLabel;
    private final JLabel _waterShotsLabel;
    private final JLabel _shipHitsLabel;
    private final JLabel _trapsHitLabel;
    private final JLabel _earthHitLabel;

    private final JTextArea _logArea;

    private int _waterShots = 0;
    private int _shipHits = 0;
    private int _trapsHit = 0;
    private int _earthHit = 0;

    public PlayerInfoPanel(GameControllerClassic gc) {

        gc.addGridObserver(2, this);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(30, 30, 30));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(260, 400));

        _lastHitLabel   = createLabel("Dernier coup : Aucun");
        _waterShotsLabel = createLabel("Tirs dans l'eau : 0");
        _shipHitsLabel  = createLabel("Cases bateaux touchées : 0 / 17");
        _earthHitLabel  = createLabel("Cases terre touchées : 0");
        _trapsHitLabel  = createLabel("Pièges touchés : 0 / 1");

        add(_lastHitLabel);
        add(Box.createVerticalStrut(10));
        add(_waterShotsLabel);
        add(_shipHitsLabel);
        add(_earthHitLabel);
        add(_trapsHitLabel);
        add(Box.createVerticalStrut(15));

        // ===== ZONE DE TEXTE (LOG) =====
        JLabel logTitle = createLabel("Historique des coups");
        logTitle.setFont(new Font("Arial", Font.BOLD, 14));
        add(logTitle);
        add(Box.createVerticalStrut(5));

        _logArea = new JTextArea(10, 20);
        _logArea.setEditable(false);
        _logArea.setLineWrap(true);
        _logArea.setWrapStyleWord(true);
        _logArea.setBackground(new Color(20, 20, 20));
        _logArea.setForeground(Color.WHITE);
        _logArea.setFont(new Font("Consolas", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(_logArea);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        add(scroll);
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Arial", Font.PLAIN, 14));
        return lbl;
    }

    private void appendLog(String text) {
        _logArea.append(text + "\n");
        _logArea.setCaretPosition(_logArea.getDocument().getLength());
    }

    @Override
    public void notifyHit(Position p, ObstacleType result) {

        _lastHitLabel.setText(
                "Dernier coup : (" + p.getX() + ", " + p.getY() + ")"
        );

        switch (result) {
            case WATER -> {
                _waterShots++;
                appendLog("💦 Tir en eau en (" + p.getX() + ", " + p.getY() + ")");
            }
            case SHIP -> {
                _shipHits++;
                appendLog("🔥 Bateau touché en (" + p.getX() + ", " + p.getY() + ")");
            }
            case EARTH -> {
                _earthHit++;
                appendLog("🟫 Terre touchée en (" + p.getX() + ", " + p.getY() + ")");
            }
            case TRAP -> {
                _trapsHit++;
                appendLog("💥 Piège déclenché en (" + p.getX() + ", " + p.getY() + ")");
            }
        }

        _waterShotsLabel.setText("Tirs dans l'eau : " + _waterShots);
        _shipHitsLabel.setText("Cases bateaux touchées : " + _shipHits + " / 17");
        _earthHitLabel.setText("Cases terre touchées : " + _earthHit);
        _trapsHitLabel.setText("Pièges touchés : " + _trapsHit + " / 1");
    }

    @Override
    public void notifySearch(Position p, int result) {
        appendLog("🔎 Sonar en (" + p.getX() + ", " + p.getY() + ") → " + result + " cible(s)");
    }
}
