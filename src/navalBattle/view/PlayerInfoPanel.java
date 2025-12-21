package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.obstacles.ObstacleType;
import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.GridObserver;

import javax.swing.*;
import java.awt.*;

public class PlayerInfoPanel extends JPanel implements GridObserver {

    private JLabel _lastHitLabel;
    private JLabel _waterShotsLabel;
    private JLabel _shipHitsLabel;
    private JLabel _trapsHitLabel;
    private JLabel _earthHitLabel;

    private int _waterShots = 0;
    private int _shipHits = 0;
    private int _trapsHit = 0;
    private int _earthHit = 0;
    private int _lastHitX = -1;
    private int _lastHitY = -1;

    public PlayerInfoPanel(GameControllerClassic gc) {
        gc.addGridObserver(2,this);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBackground(new Color(30, 30, 30));
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        _lastHitLabel = createLabel("Dernier coup : Aucun");
        _waterShotsLabel = createLabel("Tirs dans l'eau : 0");
        _shipHitsLabel = createLabel("Cases bateaux touchées : 0 / 17");
        _earthHitLabel = createLabel("Cases terre touchées : 0");
        _trapsHitLabel = createLabel("Pièges touchées : 0 / 1");

        add(_lastHitLabel);
        add(Box.createVerticalStrut(10));
        add(Box.createVerticalStrut(10));
        add(_waterShotsLabel);
        add(_shipHitsLabel);
        add(_earthHitLabel);
        add(_trapsHitLabel);
        add(Box.createVerticalStrut(10));
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Arial", Font.PLAIN, 14));
        return lbl;
    }

    @Override
    public void notifyHit(Position p, ObstacleType result) {
        // Mettre à jour le dernier coup
        _lastHitX = p.getX();
        _lastHitY = p.getY();
        _lastHitLabel.setText("Dernier coup : (" + _lastHitX + ", " + _lastHitY + ")");

        // Mettre à jour le compteur selon le type
        switch (result) {
            case WATER -> _waterShots++;
            case SHIP -> _shipHits++;
            case EARTH -> _earthHit ++;
            case TRAP -> _trapsHit ++; // rien à faire
        }

        _waterShotsLabel.setText("Tirs dans l'eau : " + _waterShots);
        _shipHitsLabel.setText("Cases bateaux touchées : " + _shipHits + " / 17");
        _earthHitLabel = createLabel("Cases terre touchées : "+_earthHit);
        _trapsHitLabel = createLabel("Pièges touchées : "+_trapsHit+" / 1");
    }

    @Override
    public void notifySearch(Position p, int result) {
        return;
    }
}
