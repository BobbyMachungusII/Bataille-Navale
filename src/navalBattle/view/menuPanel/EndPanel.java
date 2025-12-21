package navalBattle.view.menuPanel;

import navalBattle.view.NavalBattleMainView;

import javax.swing.*;
import java.awt.*;

public class EndPanel extends JPanel {

    public EndPanel(int winner, NavalBattleMainView mainFrame) {

        setLayout(new BorderLayout());
        setBackground(new Color(30, 30, 30));
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // ===== TITRE =====
        JLabel title = new JLabel("Fin de la partie", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        add(title, BorderLayout.NORTH);

        // ===== MESSAGE DE VICTOIRE =====
        JLabel result = new JLabel(
                "🏆 Victoire du joueur " + winner + " !",
                SwingConstants.CENTER
        );
        result.setFont(new Font("Arial", Font.BOLD, 22));
        result.setForeground(new Color(255, 215, 0)); // doré
        add(result, BorderLayout.CENTER);

        // ===== BOUTONS =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(new Color(30, 30, 30));

        JButton restart = createButton("🔄 Recommencer");
        restart.addActionListener(e -> mainFrame.showConfig());

        JButton quit = createButton("❌ Quitter");
        quit.addActionListener(e -> mainFrame.closeApp());

        buttonPanel.add(restart);
        buttonPanel.add(quit);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(200, 45));
        return btn;
    }
}