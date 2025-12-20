package navalBattle.view;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.obstacles.Position;
import navalBattle.model.grid.GridObserver;

import javax.swing.*;
import java.awt.*;

public class GridComputerObserverPanel extends JPanel implements GridObserver {
    private JButton[][] _gridButtons; // tableau des boutons

    public GridComputerObserverPanel(GameControllerClassic gc, NavalBattleMainView mainFrame) {

        this.setPreferredSize(new Dimension( 40, 40));
        int length = gc.getLengthGrid(2), width = gc.getWidthGrid(2);
        // INITIALISATION DU TABLEAU DE BOUTONS
        _gridButtons = new JButton[length][width];

        this.setLayout(new GridLayout(length, width));

        // CREATION DES BOUTONS
        for (int row = 0; row < length; row++) {
            for (int col = 0; col < width; col++) {
                JButton cell = new JButton();
                cell.setPreferredSize(new Dimension(40, 40));
                cell.setBackground(Color.CYAN);

                //action sur clic
                Position p = new Position(row+1,col+1);
                cell.addActionListener(e -> {
                    boolean isOk = false;
                    while(!isOk)
                    {
                        isOk = gc.humanAttack(p);
                    }
                    if(gc.onePlayerLoose()){ mainFrame.showEnd();}
                    gc.computerAttack();
                    if(gc.onePlayerLoose()){ mainFrame.showEnd();}
                });
                _gridButtons[row][col] = cell;
                this.add(cell);
            }
        }
        gc.addGridObserver(2,this);
    }
    @Override
    public void notifyHit(Position p, int result) {
        if(result == 0)
        {
            _gridButtons[p.getX()-1][p.getY()-1].setBackground(Color.BLACK);
            _gridButtons[p.getX()-1][p.getY()-1].setEnabled(false);
        }
        else
        {
            _gridButtons[p.getX()-1][p.getY()-1].setBackground(Color.RED);
            _gridButtons[p.getX()-1][p.getY()-1].setEnabled(false);
        }
    }
}