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
public class AgenceScreen extends JPanel {

    private JPanel contentArea;
    private Button activeMenuBtn;

    public AgenceScreen() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 252));

        // Sous-menu en haut
        add(buildSubMenu(), BorderLayout.NORTH);

        // Zone de contenu
        contentArea = new JPanel(new BorderLayout());
        contentArea.setBackground(new Color(245, 247, 252));
        add(contentArea, BorderLayout.CENTER);

        // Section par défaut
        showSection("Organisation");
    }

    // ── Sous-menu ─────────────────────────────────────────────────────────────
    //   Boutons alignés de droite vers gauche dans la barre.

    private JPanel buildSubMenu() {
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.X_AXIS));
        menu.setBackground(Button.COLOR_HEADER_BG);
        menu.setPreferredSize(new Dimension(0, 44));
        menu.setBorder(BorderFactory.createEmptyBorder(4, 20, 4, 20));

        // Titre de section à gauche
        JLabel sectionLabel = new JLabel("Agences & Organisation");
        sectionLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sectionLabel.setForeground(Color.WHITE);
        sectionLabel.setAlignmentY(Component.CENTER_ALIGNMENT);
        menu.add(sectionLabel);

        // Poussoir : boutons de droite vers gauche
        menu.add(Box.createHorizontalGlue());

        // Boutons sous-menu (de droite vers gauche : dernier ajouté = à droite)
        Button btnOrganisation = Button.navHeader("Organisation");
        Button btnAgences      = Button.navHeader("Agences");
        Button btnUtilisateurs = Button.navHeader("Utilisateurs");

        btnOrganisation.addActionListener(e -> { setMenuActive(btnOrganisation); showSection("Organisation"); });
        btnAgences.addActionListener(e      -> { setMenuActive(btnAgences);      showSection("Agences"); });
        btnUtilisateurs.addActionListener(e -> { setMenuActive(btnUtilisateurs); showSection("Utilisateurs"); });

        // Ordre d'ajout : gauche → droite (dernier = plus à droite)
        menu.add(btnOrganisation);
        menu.add(Box.createHorizontalStrut(8));
        menu.add(btnAgences);
        menu.add(Box.createHorizontalStrut(8));
        menu.add(btnUtilisateurs);

        // Activer le premier par défaut
        setMenuActive(btnOrganisation);

        return menu;
    }

    // ── Sections ──────────────────────────────────────────────────────────────

    private void showSection(String section) {
        contentArea.removeAll();

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);

        JLabel lbl = new JLabel(section);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lbl.setForeground(new Color(30, 40, 65));
        panel.add(lbl);

        contentArea.add(panel, BorderLayout.CENTER);
        contentArea.revalidate();
        contentArea.repaint();
    }

    // ── Utilitaires ───────────────────────────────────────────────────────────

    private void setMenuActive(Button btn) {
        if (activeMenuBtn != null) {
            activeMenuBtn.setBackground(Button.COLOR_HEADER_BG);
        }
        activeMenuBtn = btn;
        btn.setBackground(Button.COLOR_ACTIVE_BG);
    }
}
