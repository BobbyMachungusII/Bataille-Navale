package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.obstacles.ObstacleType;
import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.GridObserver;

import javax.swing.*;
import java.awt.*;

public class GridHumanObserverPanel extends JPanel implements GridObserver {

    private JPanel[][] gridCells; // tableau des cases visuelles

    public GridHumanObserverPanel(GameControllerClassic gc) {

        int rows = gc.getWidthGrid(1);    // hauteur
        int cols = gc.getLengthGrid(1);   // largeur

        setLayout(new GridLayout(rows, cols, 2, 2));
        setBackground(new Color(20, 20, 20));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gridCells = new JPanel[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                JPanel cell = new JPanel();
                cell.setPreferredSize(new Dimension(40, 40));
                cell.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                // Couleur selon le contenu
                ObstacleType type = gc.getObsTypePos(1, new Position(col + 1, row + 1)); // x=colonne, y=ligne
                switch (type) {
                    case SHIP  -> cell.setBackground(Color.WHITE);
                    case TRAP  -> cell.setBackground(new Color(160, 60, 160)); // violet doux
                    case EARTH -> cell.setBackground(new Color(210, 140, 70)); // sable
                    case null, default -> cell.setBackground(new Color(70, 130, 180)); // eau
                }

                gridCells[row][col] = cell;
                add(cell);
            }
        }

        gc.addGridObserver(1, this);
    }

    @Override
    public void notifyHit(Position p, ObstacleType result) {
        // Accès avec y=ligne, x=colonne
        JPanel cell = gridCells[p.getY() - 1][p.getX() - 1];

        switch (result) {
            case WATER -> cell.setBackground(new Color(40, 40, 40));
            case SHIP  -> cell.setBackground(Color.RED);
            case TRAP  -> cell.setBackground(Color.MAGENTA);
            case EARTH -> cell.setBackground(Color.GREEN);
        }
        cell.setEnabled(false);
    }

    @Override
    public void notifySearch(Position p, int result) {
        return;
    }
}
