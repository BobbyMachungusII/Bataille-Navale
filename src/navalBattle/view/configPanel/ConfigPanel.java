package navalBattle.view.configPanel;

import navalBattle.controller.GameControllerClassic;
import navalBattle.view.NavalBattleMainView;

import javax.swing.*;
import java.awt.*;

public class ConfigPanel extends JPanel {

    public ConfigPanel(GameControllerClassic gc, NavalBattleMainView mainFrame) {

        setLayout(new BorderLayout());
        setBackground(new Color(30, 30, 30));

        // ===== TITRE =====
        JLabel title = new JLabel("Configuration de la partie", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));
        add(title, BorderLayout.NORTH);

        // ===== PANEL CENTRAL =====
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(new Color(30, 30, 30));
        center.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));

        // ===== TAILLE GRILLE =====
        JLabel lSize = new JLabel("Taille de la grille (6 à 10)");
        lSize.setForeground(Color.WHITE);

        JTextField fieldSize = new JTextField(5);
        fieldSize.setMaximumSize(new Dimension(80, 30));

        JPanel sizePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        sizePanel.setBackground(new Color(30, 30, 30));
        sizePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        sizePanel.add(lSize);
        sizePanel.add(fieldSize);


        // ===== OPTIONS =====
        JCheckBox randObs = new JCheckBox("Placement manuel des bateaux");
        JCheckBox island = new JCheckBox("Mode île");
        JCheckBox islandSize = new JCheckBox("Île proportionnée");
        JCheckBox iaMode = new JCheckBox("IA intelligente");

        JCheckBox[] boxes = {randObs, island, islandSize, iaMode };
        for (JCheckBox box : boxes) {
            box.setBackground(new Color(30, 30, 30));
            box.setForeground(Color.WHITE);
        }

        islandSize.setEnabled(false);
        island.addActionListener(e ->
                islandSize.setEnabled(island.isSelected())
        );

        // ===== BOUTON CONTINUER =====
        JButton end = new JButton("Continuer");
        end.setFont(new Font("Arial", Font.BOLD, 16));
        end.setPreferredSize(new Dimension(180, 45));
        end.setAlignmentX(Component.CENTER_ALIGNMENT);

        end.addActionListener(e -> {
            try {
                int size = Integer.parseInt(fieldSize.getText());

                if (size < 6 || size > 10) {
                    JOptionPane.showMessageDialog(this,
                            "La taille doit être comprise entre 6 et 10");
                    return;
                }

                gc.setUpGame(
                        size,
                        !randObs.isSelected(),
                        island.isSelected(),
                        islandSize.isSelected(),
                        iaMode.isSelected()
                );

                if(randObs.isSelected())
                {
                    mainFrame.showShipPlacement(size);
                    return;
                }
                mainFrame.showGame();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Veuillez entrer un nombre valide");
            }
        });

        // ===== AJOUT AU PANEL CENTRAL =====
        center.add(sizePanel);
        center.add(Box.createVerticalStrut(20));
        center.add(randObs);
        center.add(island);
        center.add(Box.createHorizontalStrut(20));
        center.add(islandSize);
        center.add(Box.createVerticalStrut(10));
        center.add(iaMode);
        center.add(Box.createVerticalStrut(30));
        center.add(end);

        add(center, BorderLayout.CENTER);
    }
}
