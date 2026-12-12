package inventory.ui.components.screen;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import inventory.feature.applicationService.Session;

public class ErrorNotFoundUser extends JPanel {

    public ErrorNotFoundUser(String message) {
        Session currentUser = new Session();
        if (currentUser.isLoggedIn()) {
            setVisible(false);
            return;
        }

        setLayout(new GridBagLayout());
        setOpaque(false);

        JPanel notFound = new JPanel(new BorderLayout(12, 8));
        notFound.setOpaque(true);
        notFound.setBackground(new Color(255, 242, 204));
        notFound.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 184, 0), 1),
            BorderFactory.createEmptyBorder(20, 28, 20, 28)
        ));

        JLabel messageError = new JLabel(
            "<html><div style='text-align:center;'>" + escapeHtml(message) + "</div></html>",
            SwingConstants.CENTER
        );
        messageError.setFont(new Font("Segoe UI", Font.ITALIC | Font.BOLD, 15));
        messageError.setForeground(new Color(133, 100, 4));

        notFound.add(messageError, BorderLayout.CENTER);
        add(notFound);
    }

    private static String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;");
    }
}
