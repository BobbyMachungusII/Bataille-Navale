package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.Position;
import navalBattle.model.grid.GridObserver;

import javax.swing.*;
import java.awt.*;

public class GridHumanObserverPanel extends JPanel implements GridObserver {

    private JPanel[][] gridCells; // tableau des cases visuelles

    public GridHumanObserverPanel(GameControllerClassic gc) {
        int length = gc.getLengthGrid(1), width = gc.getWidthGrid(1);

        this.setLayout(new GridLayout(length, width));

        // INITIALISATION DU TABLEAU DE BOUTONS
        gridCells = new JPanel[length][width];

        // CREATION DES CASES VISUELLES
        for (int row = 0; row < length; row++) {
            for (int col = 0; col < width; col++) {
                JPanel cell = new JPanel();

                // taille standard des cases (modulable)
                cell.setPreferredSize(new Dimension(40, 40));

                // couleur initiale
                if(gc.haveShip(new Position(row,col)))
                {
                    cell.setBackground(Color.BLACK);
                }
                else
                {
                    cell.setBackground(Color.CYAN);
                }
                cell.setBackground(Color.CYAN);
                cell.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                gridCells[row][col] = cell;
                this.add(cell);
            }
        }
    }
}
