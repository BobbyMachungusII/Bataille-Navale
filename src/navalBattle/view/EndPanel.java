package navalBattle.view;

import javax.swing.*;
import java.awt.*;

public class EndPanel extends JPanel {
    public EndPanel(int winner, NavalBattleMainView mainFrame)
    {
        this.setPreferredSize(new Dimension( 40, 40));
        this.setLayout(new BorderLayout(10, 10));

        JLabel text = new JLabel(
                "Victoire du joueur " + winner,
                SwingConstants.CENTER
        );
        text.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton restart = new JButton("Recommencer");
        restart.addActionListener(e -> mainFrame.showConfig());

        JButton quit = new JButton("Quitter");
        quit.addActionListener(e -> mainFrame.closeApp());

        buttonPanel.add(restart);
        buttonPanel.add(quit);

        this.add(text, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH);
    }
}