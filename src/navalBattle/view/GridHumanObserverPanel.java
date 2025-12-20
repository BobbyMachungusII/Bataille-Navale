package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.grid.GridObserver;

import javax.swing.*;
import java.awt.*;

public class GridHumanObserverPanel extends JPanel implements GridObserver {

    private JPanel[][] _gridCells; // tableau des cases visuelles

    public GridHumanObserverPanel(GameControllerClassic gc) {
        this.setPreferredSize(new Dimension( 40, 40));

        int length = gc.getLengthGrid(1), width = gc.getWidthGrid(1);

        this.setLayout(new GridLayout(length, width));

        // INITIALISATION DU TABLEAU DE BOUTONS
        _gridCells = new JPanel[length][width];

        // CREATION DES CASES VISUELLES
        for (int row = 0; row < length; row++) {
            for (int col = 0; col < width; col++) {
                JPanel cell = new JPanel();

                // taille standard des cases (modulable)
                cell.setPreferredSize(new Dimension(40, 40));

                // couleur initiale
                switch (gc.getObsTypePos(1,new Position(row,col)))
                {
                    case SHIP -> cell.setBackground(Color.white);
                    case TRAP -> cell.setBackground(Color.MAGENTA);
                    case EARTH -> cell.setBackground(Color.ORANGE);
                    case null, default -> cell.setBackground(Color.CYAN);
                }
                cell.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                _gridCells[row][col] = cell;
                this.add(cell);
            }
        }
        gc.addGridObserver(1,this);
    }

    @Override
    public void notifyHit(Position p, int result) {
        if(result ==0)
        {
            _gridCells[p.getX()][p.getY()].setBackground(Color.BLACK);
        }
        else
        {
            _gridCells[p.getX()][p.getY()].setBackground(Color.RED);
        }
    }
}