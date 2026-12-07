package inventory.ui.screen;

import inventory.ui.components.button.Button;

import javax.swing.*;
import java.awt.*;

/**
 * Écran de gestion des agences et de l'organisation.
 *
 * Layout :
 *   NORTH  → Sous-menu horizontal (boutons de droite vers gauche)
 *   CENTER → Contenu de la section active
 */
public class ImplentationScreen extends Screen {

    private JPanel contentArea;
    private Button activeMenuBtn;

    public ImplentationScreen() {
        super(null); // pas de titre en NORTH — le sous-menu joue ce rôle

        // Sous-menu au-dessus du contenu
        JPanel subMenu = buildSubMenu();
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(subMenu, BorderLayout.NORTH);

        contentArea = new JPanel(new BorderLayout());
        contentArea.setBackground(new Color(245, 247, 252));
        wrapper.add(contentArea, BorderLayout.CENTER);

        contentPanel.add(wrapper, BorderLayout.CENTER);

        // Section par défaut
        showSection("Organisation");
    }

    // ── Sous-menu ─────────────────────────────────────────────────────────────

    private JPanel buildSubMenu() {
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.X_AXIS));
        menu.setBackground(Button.COLOR_HEADER_BG);
        menu.setPreferredSize(new Dimension(0, 44));
        menu.setBorder(BorderFactory.createEmptyBorder(4, 20, 4, 20));

        JLabel sectionLabel = new JLabel("Agences & Organisation");
        sectionLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sectionLabel.setForeground(Color.WHITE);
        sectionLabel.setAlignmentY(Component.CENTER_ALIGNMENT);
        menu.add(sectionLabel);

        menu.add(Box.createHorizontalGlue());

        Button btnOrganisation = Button.navHeader("Organisation");
        Button btnAgences = Button.navHeader("Agences");
        Button btnUtilisateurs = Button.navHeader("Utilisateurs");

        btnOrganisation.addActionListener(e -> { setMenuActive(btnOrganisation); showSection("Organisation"); });
        btnAgences.addActionListener(e -> { setMenuActive(btnAgences); showSection("Agences"); });
        btnUtilisateurs.addActionListener(e -> { setMenuActive(btnUtilisateurs); showSection("Utilisateurs"); });

        menu.add(btnOrganisation);
        menu.add(Box.createHorizontalStrut(8));
        menu.add(btnAgences);
        menu.add(Box.createHorizontalStrut(8));
        menu.add(btnUtilisateurs);

        setMenuActive(btnOrganisation);
        return menu;
    }

    // ── Sections ──────────────────────────────────────────────────────────────

    private void showSection(String section) {
        contentArea.removeAll();

        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        try {
            switch (section) {
                case "Organisation":
                    OrganizationScreen orgScreen = new OrganizationScreen();
                    panel.add(orgScreen, BorderLayout.CENTER);
                    break;

                case "Agences":
                    AgenceScreen agenceScreen = new AgenceScreen();
                    panel.add(agenceScreen, BorderLayout.CENTER);
                    break;

                default:
                    JLabel lbl = new JLabel(section, SwingConstants.CENTER);
                    lbl.setFont(new Font("Segoe UI", Font.BOLD, 22));
                    lbl.setForeground(new Color(30, 40, 65));
                    panel.add(lbl, BorderLayout.CENTER);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            JLabel err = new JLabel("Erreur lors du chargement : " + e.getMessage(), SwingConstants.CENTER);
            err.setForeground(new Color(220, 53, 69));
            panel.add(err, BorderLayout.CENTER);
        }

        contentArea.add(panel, BorderLayout.CENTER);
        contentArea.revalidate();
        contentArea.repaint();
    }

    private void setMenuActive(Button btn) {
        if (activeMenuBtn != null) activeMenuBtn.setBackground(Button.COLOR_HEADER_BG);
        activeMenuBtn = btn;
        btn.setBackground(Button.COLOR_ACTIVE_BG);
    }
}
