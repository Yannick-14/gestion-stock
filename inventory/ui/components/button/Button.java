package inventory.ui.components.button;

import javax.swing.*;
import java.awt.*;

/**
 * Bouton stylisé générique.
 *
 * <h3>Factory methods centralisées</h3>
 * <ul>
 *   <li>{@link #navSidebar(String)}  — bouton de navigation latérale (sidebar)</li>
 *   <li>{@link #navSidebarActive(String)} — même chose mais en état actif (bleu)</li>
 *   <li>{@link #navHeader(String)}   — bouton de la barre de titre (header)</li>
 *   <li>{@link #navAuth(String)}     — bouton Connexion / Déconnexion</li>
 * </ul>
 */
public class Button extends JButton {

    // ── Couleurs de référence ────────────────────────────────────────────────
    public static final Color COLOR_SIDEBAR_BG   = new Color(30, 40, 65);
    public static final Color COLOR_HEADER_BG    = new Color(20, 40, 65);
    public static final Color COLOR_AUTH_BG      = new Color(45, 60, 90);
    public static final Color COLOR_ACTIVE_BG    = new Color(52, 120, 246);
    public static final Color COLOR_INACTIVE_BG  = COLOR_SIDEBAR_BG;

    // ── Dimensions de référence ──────────────────────────────────────────────
    public static final Dimension DIM_SIDEBAR = new Dimension(220, 44);
    public static final Dimension DIM_HEADER  = new Dimension(130, 40);

    // ── Styles ──────────────────────────────────────────────────────────────
    public enum Style { PRIMARY, SECONDARY, DANGER }

    // ── Constructeurs de base ────────────────────────────────────────────────

    public Button(String text) {
        this(text, Style.PRIMARY);
    }

    public Button(String text, Style style) {
        super(text);
        applyStyle(style);
        setFocusPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setFont(new Font("Segoe UI", Font.BOLD, 13));
        setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
    }

    // ── Factory methods — Navigation latérale (sidebar) ─────────────────────

    /**
     * Bouton de menu latéral, état inactif (fond sombre).
     */
    public static Button navSidebar(String text) {
        Button btn = new Button(text, Style.SECONDARY);
        btn.setMaximumSize(DIM_SIDEBAR);
        btn.setPreferredSize(DIM_SIDEBAR);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setHorizontalAlignment(SwingConstants.CENTER);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.setBackground(COLOR_SIDEBAR_BG);
        return btn;
    }

    /**
     * Bouton de menu latéral, état actif (bleu).
     */
    public static Button navSidebarActive(String text) {
        Button btn = navSidebar(text);
        btn.setBackground(COLOR_ACTIVE_BG);
        return btn;
    }

    // ── Factory method — Barre de titre (header) ─────────────────────────────

    /**
     * Bouton affiché dans la barre de titre (header horizontal).
     * Aligné à droite, placé dans un conteneur RTL.
     */
    public static Button navHeader(String text) {
        Button btn = new Button(text, Style.SECONDARY);
        btn.setMaximumSize(DIM_HEADER);
        btn.setPreferredSize(DIM_HEADER);
        btn.setAlignmentY(Component.CENTER_ALIGNMENT);
        btn.setHorizontalAlignment(SwingConstants.CENTER);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));
        btn.setBackground(COLOR_HEADER_BG);
        return btn;
    }

    // ── Factory method — Bouton Connexion / Déconnexion ──────────────────────

    /**
     * Bouton d'authentification (Connexion / Déconnexion), épinglé en bas sidebar.
     */
    public static Button navAuth(String text) {
        Button btn = new Button(text, Style.SECONDARY);
        btn.setMaximumSize(DIM_SIDEBAR);
        btn.setPreferredSize(DIM_SIDEBAR);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setHorizontalAlignment(SwingConstants.CENTER);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.setBackground(COLOR_AUTH_BG);
        return btn;
    }

    // ── Style interne ────────────────────────────────────────────────────────

    private void applyStyle(Style style) {
        switch (style) {
            case PRIMARY:
                setBackground(COLOR_ACTIVE_BG);
                setForeground(Color.WHITE);
                break;
            case SECONDARY:
                setBackground(new Color(80, 80, 80));
                setForeground(Color.WHITE);
                break;
            case DANGER:
                setBackground(new Color(220, 53, 69));
                setForeground(Color.WHITE);
                break;
        }
        setOpaque(true);
        setBorderPainted(false);
    }
}
