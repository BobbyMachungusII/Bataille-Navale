package navalBattle.view.configPanel;

import navalBattle.controller.GameControllerClassic;
import navalBattle.model.grid.Direction;
import navalBattle.model.Position;
import navalBattle.model.obstacles.ship.ShipFactory;
import navalBattle.model.obstacles.ship.ShipType;
import navalBattle.model.obstacles.traps.BlackHole;
import navalBattle.view.NavalBattleMainView;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ShipPlacementPanel extends JPanel {

    private JPanel[][] _gridCells;
    private ShipType _currentShip;
    private Direction _currentDirection = Direction.NORTH;
    private final List<ShipType> _shipsToPlace = new ArrayList<>();
    private final GameControllerClassic _gc;
    public ShipPlacementPanel(GameControllerClassic gc, NavalBattleMainView mainFrame, int gridSize) {
        this._gc = gc;

        setLayout(new BorderLayout());
        setBackground(new Color(30, 30, 30));

        // Liste des bateaux à placer
        _shipsToPlace.add(ShipType.AIRCRAFTCARRIER);
        _shipsToPlace.add(ShipType.DESTROYER);
        _shipsToPlace.add(ShipType.CRUISER);
        _shipsToPlace.add(ShipType.SUBMARINE);
        _shipsToPlace.add(ShipType.TORPEDO);

        _currentShip = _shipsToPlace.get(0);

        // ===== Grille =====
        JPanel gridPanel = new JPanel(new GridLayout(gridSize, gridSize, 2, 2));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        gridPanel.setBackground(new Color(20, 20, 20));

        _gridCells = new JPanel[gridSize][gridSize];

        for (int row = 0; row < gridSize; row++) {
            for (int col = 0; col < gridSize; col++) {
                JPanel cell = new JPanel();
                cell.setPreferredSize(new Dimension(40, 40));
                cell.setBackground(new Color(70, 130, 180));
                cell.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                final int r = row;
                final int c = col;
                cell.addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(java.awt.event.MouseEvent e) {
                        placeShip(r, c);
                    }
                });

                _gridCells[row][col] = cell;
                gridPanel.add(cell);
            }
        }

        add(gridPanel, BorderLayout.CENTER);

        // ===== Panel côté sélection =====
        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(new Color(30, 30, 30));

        JLabel shipLabel = new JLabel("Bateau : " + _currentShip);
        shipLabel.setForeground(Color.WHITE);
        shipLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton rotateButton = new JButton("Changer direction");
        rotateButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        rotateButton.addActionListener(e -> {
            switch (_currentDirection) {
                case NORTH -> _currentDirection = Direction.EAST;
                case EAST -> _currentDirection = Direction.SOUTH;
                case SOUTH -> _currentDirection = Direction.WEST;
                default -> _currentDirection = Direction.NORTH;
            }
            rotateButton.setText("Direction : " + _currentDirection);
        });

        JButton nextShipButton = new JButton("Bateau suivant");
        nextShipButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        nextShipButton.addActionListener(e -> {
            int idx = _shipsToPlace.indexOf(_currentShip);
            if (idx < _shipsToPlace.size() - 1) {
                _currentShip = _shipsToPlace.get(idx + 1);
            }
            shipLabel.setText("Bateau : " + _currentShip);
        });

        JButton finishButton = new JButton("Terminer placement");
        finishButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        finishButton.addActionListener(e -> {
            _gc.addObsRand(new BlackHole(1,1));
            mainFrame.showGame();
        });

        sidePanel.add(Box.createVerticalStrut(20));
        sidePanel.add(shipLabel);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(rotateButton);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(nextShipButton);
        sidePanel.add(Box.createVerticalStrut(30));
        sidePanel.add(finishButton);

        add(sidePanel, BorderLayout.EAST);
    }

    private void placeShip(int row, int col) {
        // Transformation de l'index en Position (x=colonne+1, y=ligne+1)
        Position pos = new Position(col + 1, row + 1);

        boolean ok = false;
        switch (_currentShip) {
            case AIRCRAFTCARRIER -> ok = _gc.addShipAtPosition(ShipFactory.createAirCraftCarrier(), pos, _currentDirection);
            case DESTROYER -> ok = _gc.addShipAtPosition(ShipFactory.createDestroyer(), pos, _currentDirection);
            case CRUISER -> ok = _gc.addShipAtPosition(ShipFactory.createCruiser(), pos, _currentDirection);
            case SUBMARINE -> ok = _gc.addShipAtPosition(ShipFactory.createSubmarine(), pos, _currentDirection);
            case TORPEDO -> ok = _gc.addShipAtPosition(ShipFactory.createTorpedo(), pos, _currentDirection);
        }

        if (ok) {
            _gridCells[row][col].setBackground(Color.WHITE);
        } else {
            JOptionPane.showMessageDialog(this, "Impossible de placer le bateau ici !");
        }
    }
}

