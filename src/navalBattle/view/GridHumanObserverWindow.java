package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.Position;
import navalBattle.model.grid.GridObserver;

import javax.swing.*;
import java.awt.*;

public class GridHumanObserverWindow extends JFrame implements GridObserver {

    private JPanel[][] gridCells; // tableau des cases visuelles

    public GridHumanObserverWindow(GameControllerClassic gc) {
        super("Bataille Navale - Grille Observateur");

        int length = gc.getLengthGrid(1), width = gc.getWidthGrid(1);
        // INITIALISATION DU TABLEAU DE BOUTONS
        gridCells = new JPanel[length][width];

        // PANEL PRINCIPAL AVEC GRIDLAYOUT
        JPanel gridPanel = new JPanel(new GridLayout(length, width));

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

                // bordures pour visualiser les cases
                cell.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                gridCells[row][col] = cell;
                gridPanel.add(cell);
            }
        }

        // AJOUT DU PANEL DANS LA FENÊTRE
        this.add(gridPanel);

        // PARAMETRES DE LA FENÊTRE
        this.pack();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // centre la fenêtre
        this.setVisible(true);
    }
}
