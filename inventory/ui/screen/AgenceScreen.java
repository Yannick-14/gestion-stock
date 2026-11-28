package inventory.ui.screen;

import javax.swing.*;
import java.awt.*;

public class AgenceScreen extends JPanel {
    // private Button activeButton;
    public AgenceScreen() {
        setLayout(new BorderLayout());
        JLabel title = new JLabel("Gerer votre Organisation et les agences");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(new Color(30, 40, 65));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel menu = buildNavAgence();
        add(menu);

        add(title);

        revalidate();
        repaint();
    }

    private JPanel buildNavAgence(){
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.X_AXIS));
        menu.setBackground(new Color(30, 40, 65));
        menu.setPreferredSize(new Dimension(0, 30));
        menu.setBorder(BorderFactory.createEmptyBorder(16, 0, 16, 0));

        Button btnHome = new Button();

        menu.add(btnHome);
        menu.add(Box.createVerticalStrut(4));

        return menu;
    }
}
