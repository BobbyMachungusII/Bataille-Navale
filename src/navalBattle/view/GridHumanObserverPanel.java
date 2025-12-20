package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.obstacles.ObstacleType;
import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.GridObserver;

import javax.swing.*;
import java.awt.*;

public class GridHumanObserverPanel extends JPanel implements GridObserver {

    private JPanel[][] _gridCells;

    public GridHumanObserverPanel(GameControllerClassic gc) {

        int length = gc.getLengthGrid(1);
        int width  = gc.getWidthGrid(1);

        setLayout(new GridLayout(length, width, 2, 2));
        setBackground(new Color(20, 20, 20));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        _gridCells = new JPanel[length][width];

        for (int row = 0; row < length; row++) {
            for (int col = 0; col < width; col++) {

                JPanel cell = new JPanel();
                cell.setPreferredSize(new Dimension(40, 40));
                cell.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                // Couleur selon le contenu
                switch (gc.getObsTypePos(1, new Position(row + 1, col + 1))) {
                    case SHIP  -> cell.setBackground(Color.WHITE);
                    case TRAP  -> cell.setBackground(new Color(160, 60, 160)); // violet doux
                    case EARTH -> cell.setBackground(new Color(210, 140, 70)); // sable
                    case null, default -> cell.setBackground(new Color(70, 130, 180)); // eau
                }

                _gridCells[row][col] = cell;
                add(cell);
            }
        }

        gc.addGridObserver(1, this);
    }

    @Override
    public void notifyHit(Position p, ObstacleType result) {
        JPanel cell = _gridCells[p.getY() - 1][p.getX() - 1];

        switch (result) {
            case WATER -> cell.setBackground(new Color(40, 40, 40));
            case SHIP  -> cell.setBackground(Color.RED);
            case TRAP  -> cell.setBackground(Color.MAGENTA);
            case EARTH -> cell.setBackground(Color.GREEN);
        }

        cell.setEnabled(false);
    }
}
