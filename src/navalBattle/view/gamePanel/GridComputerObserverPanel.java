package navalBattle.view.gamePanel;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.obstacles.ObstacleType;
import navalBattle.model.Position;
import navalBattle.model.grid.GridObserver;
import navalBattle.view.NavalBattleMainView;

import javax.swing.*;
import java.awt.*;

public class GridComputerObserverPanel extends JPanel implements GridObserver {

    private JButton[][] _gridButtons;

    public GridComputerObserverPanel(GameControllerClassic gc, NavalBattleMainView mainFrame) {

        int length = gc.getLengthGrid(2);
        int width  = gc.getWidthGrid(2);

        setLayout(new GridLayout(length, width, 2, 2));
        setBackground(new Color(20, 20, 20));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        _gridButtons = new JButton[length][width];

        for (int row = 0; row < length; row++) {
            for (int col = 0; col < width; col++) {

                JButton cell = new JButton();
                cell.setPreferredSize(new Dimension(40, 40));
                cell.setFocusPainted(false);
                cell.setBackground(new Color(70, 130, 180));
                cell.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                // ✅ x = colonne, y = ligne
                Position p = new Position(col + 1, row + 1);

                cell.addActionListener(e -> {
                    boolean isOk = false;
                    isOk = gc.humanAttack(p);

                    if (gc.onePlayerLoose()) {
                        mainFrame.showEnd();
                        return;
                    }

                    if(isOk)
                    {
                        gc.computerAttack();
                    }

                    if (gc.onePlayerLoose()) {
                        mainFrame.showEnd();
                    }
                });

                _gridButtons[row][col] = cell;
                add(cell);
            }
        }

        gc.addGridObserver(2, this);
    }

    @Override
    public void notifyHit(Position p, ObstacleType result) {
        JButton cell = _gridButtons[p.getY() - 1][p.getX() - 1];

        switch (result) {
            case WATER -> cell.setBackground(new Color(40, 40, 40));
            case SHIP  -> cell.setBackground(Color.RED);
            case TRAP  -> cell.setBackground(Color.MAGENTA);
            case EARTH -> cell.setBackground(Color.GREEN);
        }
        cell.setEnabled(false);
    }
    public void notifySearch(Position p, int result)
    {
        _gridButtons[p.getY() - 1][p.getX() - 1].setText(String.valueOf(result));
        JOptionPane.showMessageDialog(this, "Il y a "+result+" cases bateaux autour de cette position");
    }
}
