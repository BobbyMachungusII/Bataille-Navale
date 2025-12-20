package navalBattle.view;

import navalBattle.controller.GameControllerClassic;

import javax.swing.*;
import java.awt.*;

public class ConfigPanel extends JPanel {
    public ConfigPanel(GameControllerClassic gc, NavalBattleMainView mainFrame)
    {
        this.setPreferredSize(new Dimension( 800, 800));
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel lSize = new JLabel("Choisir la taille (entre 6 et 10) :");

        JTextField fieldSize = new JTextField(5);
        JCheckBox randObs = new JCheckBox("Placement des bateau aléatoire");
        JCheckBox island = new JCheckBox("Mode île");
        JCheckBox islandSize = new JCheckBox("Île proportionnée");
        islandSize.setEnabled(false);

        JCheckBox iaMode = new JCheckBox("IA intelligente");

        island.addActionListener(e ->
                islandSize.setEnabled(island.isSelected())
        );

        JButton end = new JButton("Continuer");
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

                mainFrame.showGame();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Veuillez entrer un nombre valide");
            }
        });

        // Ajout des composants
        this.add(lSize);
        this.add(fieldSize);
        this.add(island);
        this.add(islandSize);
        this.add(iaMode);
        this.add(Box.createVerticalStrut(10));
        this.add(end);
    }
}
