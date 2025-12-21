package navalBattle.view.menuPanel;

import navalBattle.view.NavalBattleMainView;

import javax.swing.*;
import java.awt.*;

public class MainMenuPanel extends JPanel {

    public MainMenuPanel(NavalBattleMainView mainFrame) {

        // Panel principal
        setLayout(new BorderLayout());
        setBackground(new Color(30, 30, 30)); // fond sombre

        // ===== TITRE =====
        JLabel title = new JLabel("Naval Battle", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(40, 10, 40, 10));

        // ===== BOUTON START =====
        JButton start = new JButton("Start");
        start.setFont(new Font("Arial", Font.BOLD, 18));
        start.setPreferredSize(new Dimension(160, 50));
        start.setFocusPainted(false);

        start.addActionListener(e -> mainFrame.showConfig());

        // Panel bouton (centrage)
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(30, 30, 30));
        centerPanel.add(start);

        // ===== AJOUT =====
        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
}
