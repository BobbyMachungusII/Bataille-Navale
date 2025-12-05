package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.Position;
import navalBattle.model.grid.GridObserver;

import javax.swing.*;
import java.awt.*;

public class GridComputerObserverWindow extends JFrame implements GridObserver {
    private JButton[][] gridButtons; // tableau des boutons

    public GridComputerObserverWindow(GameControllerClassic gc) {
        super("Bataille Navale - Grille Observateur");

        int length = gc.getLengthGrid(2), width = gc.getWidthGrid(2);
        // INITIALISATION DU TABLEAU DE BOUTONS
        gridButtons = new JButton[length][width];

        // PANEL PRINCIPAL AVEC GRIDLAYOUT
        JPanel gridPanel = new JPanel(new GridLayout(length, width));

        // CREATION DES BOUTONS
        for (int row = 0; row < length; row++) {
            for (int col = 0; col < width; col++) {
                JButton cell = new JButton();
                cell.setPreferredSize(new Dimension(40, 40));
                cell.setBackground(Color.CYAN);

                //action sur clic
                Position p = new Position(row,col);
                cell.addActionListener(e -> {
                    gc.playerAttack(p);
                });
                gridButtons[row][col] = cell;
                gridPanel.add(cell);
            }
        }

        // AJOUT DU PANEL DANS LA FENÊTRE
        this.add(gridPanel);

        // PARAMETRES DE LA FENÊTRE
        this.pack();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // centre l’écran
        this.setVisible(true);
    }
}
