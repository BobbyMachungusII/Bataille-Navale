package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.GridObserver;

import javax.swing.*;
import java.awt.*;

public class GridComputerObserverPanel extends JPanel implements GridObserver {

    private JButton[][] gridButtons;

    public GridComputerObserverPanel(GameControllerClassic gc, NavalBattleMainView mainFrame) {

        int length = gc.getLengthGrid(2);
        int width  = gc.getWidthGrid(2);

        setLayout(new GridLayout(length, width, 2, 2));
        setBackground(new Color(20, 20, 20));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        gridButtons = new JButton[length][width];

        for (int row = 0; row < length; row++) {
            for (int col = 0; col < width; col++) {

                JButton cell = new JButton();
                cell.setPreferredSize(new Dimension(40, 40));
                cell.setFocusPainted(false);
                cell.setBackground(new Color(70, 130, 180)); // bleu océan
                cell.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                Position p = new Position(row + 1, col + 1);

                cell.addActionListener(e -> {

                    boolean isOk = false;
                    while (!isOk) {
                        isOk = gc.humanAttack(p);
                    }

                    if (gc.onePlayerLoose()) {
                        mainFrame.showEnd();
                        return;
                    }

                    gc.computerAttack();

                    if (gc.onePlayerLoose()) {
                        mainFrame.showEnd();
                    }
                });

                gridButtons[row][col] = cell;
                add(cell);
            }
        }

        gc.addGridObserver(2, this);
    }

    @Override
    public void notifyHit(Position p, int result) {
        JButton cell = gridButtons[p.getX() - 1][p.getY() - 1];

        if (result == 0) {
            cell.setBackground(new Color(40, 40, 40)); // raté
        } else {
            cell.setBackground(Color.RED); // touché
        }

        cell.setEnabled(false);
    }
}
