package inventory.ui.screen;

import javax.swing.*;
import java.awt.*;

public abstract class Screen extends JPanel {
    protected final JPanel contentPanel;

    protected Screen(String title) {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 252));

        if (title != null && !title.isBlank()) {
            JLabel lblTitle = new JLabel(title);
            lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
            lblTitle.setForeground(new Color(30, 40, 65));
            lblTitle.setBorder(BorderFactory.createEmptyBorder(16, 20, 12, 20));
            add(lblTitle, BorderLayout.NORTH);
        }

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setOpaque(false);
        add(contentPanel, BorderLayout.CENTER);
    }
}
