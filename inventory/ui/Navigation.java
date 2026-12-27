package inventory.ui;

import inventory.ui.screen.ImplentationScreen;
import inventory.ui.screen.ArticleScreen;
import inventory.ui.screen.HomeScreen;
import inventory.ui.screen.LoginScreen;
import inventory.ui.screen.StockMovementScreen;
import inventory.ui.components.button.Button;

import inventory.feature.applicationService.Session;

import javax.swing.*;
import java.awt.*;

/**
 * Navigation principale de l'application.
 *
 * Layout :
 *   NORTH  → Header bar  (logo à gauche, boutons de droite vers gauche)
 *   WEST   → Sidebar     (menus centrés verticalement)
 *   CENTER → Zone de contenu
 */
public class Navigation extends JPanel {

    private final JPanel contentArea;
    private final Session session = new Session();

    private Button activeButton;
    private Button btnHome;
    private Button btnAuth;

    public Navigation() {
        setLayout(new BorderLayout());

        add(buildHeaderBar(), BorderLayout.NORTH);
        add(buildSidebar(),   BorderLayout.WEST);

        contentArea = new JPanel(new BorderLayout());
        contentArea.setBackground(new Color(245, 247, 252));
        add(contentArea, BorderLayout.CENTER);

        showScreen(new HomeScreen());
    }

    // ── Écran de connexion ────────────────────────────────────────────────────

    private void openLoginScreen() {
        if (activeButton != null) {
            activeButton.setBackground(Button.COLOR_INACTIVE_BG);
            activeButton = null;
        }

        LoginScreen loginScreen = new LoginScreen();

        loginScreen.setOnAuthResult(result -> {
            JOptionPane.showMessageDialog(
                this,
                result.getMessage(),
                result.isSuccess() ? "Succès" : "Erreur",
                result.isSuccess() ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE
            );

            if (result.isSuccess()) {
                updateAuthButton();
            }

            if (result.isRedirect()) {
                if (btnHome != null) setActive(btnHome);
                showScreen(new HomeScreen());
            }
        });

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);
        wrapper.add(loginScreen);
        showScreen(wrapper);
    }

    // ── Header bar ───────────────────────────────────────────────────────────
    //   Logo à gauche, boutons alignés de droite vers gauche (ComponentOrientation RTL).

    private JPanel buildHeaderBar() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));
        header.setBackground(Button.COLOR_HEADER_BG);
        header.setPreferredSize(new Dimension(0, 50));
        header.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));

        // Logo — toujours à gauche
        JLabel logo = new JLabel("Gestion Stock");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 17));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentY(Component.CENTER_ALIGNMENT);
        header.add(logo);

        // Poussoir : force les boutons suivants vers la droite
        header.add(Box.createHorizontalGlue());

        // Boutons de droite vers gauche (dernier ajouté = le plus à droite)
        Button btnAgence = Button.navHeader("Agence");
        btnAgence.addActionListener(e -> showScreen(new ImplentationScreen()));
        header.add(btnAgence);
        header.add(Box.createHorizontalStrut(8));

        return header;
    }

    // ── Sidebar ───────────────────────────────────────────────────────────────
    //   Menus centrés horizontalement, répartis verticalement au centre.

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(Button.COLOR_SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(16, 0, 16, 0));

        // ── Poussoir haut : centre les boutons verticalement
        sidebar.add(Box.createVerticalGlue());

        // Entrées de navigation
        btnHome               = Button.navSidebar("Accueil");
        Button btnArticle     = Button.navSidebar("Insertion Article");
        Button btnMouvement   = Button.navSidebar("Mouvement de Stock");

        btnHome.addActionListener(e     -> { setActive(btnHome);       showScreen(new HomeScreen()); });
        btnArticle.addActionListener(e  -> { setActive(btnArticle);    showScreen(new ArticleScreen()); });
        btnMouvement.addActionListener(e-> { setActive(btnMouvement);  showScreen(new StockMovementScreen()); });

        sidebar.add(btnHome);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(btnArticle);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(btnMouvement);

        // ── Poussoir bas : pousse le bouton Auth tout en bas
        sidebar.add(Box.createVerticalGlue());

        // Bouton Connexion / Déconnexion — épinglé en bas
        btnAuth = Button.navAuth(session.isLoggedIn() ? "Déconnexion" : "Connexion");
        btnAuth.addActionListener(e -> {
            if (session.isLoggedIn()) {
                session.logout();
                updateAuthButton();
                JOptionPane.showMessageDialog(
                    this,
                    "Vous avez été déconnecté.",
                    "Déconnexion",
                    JOptionPane.INFORMATION_MESSAGE
                );
                if (btnHome != null) setActive(btnHome);
                showScreen(new HomeScreen());
            } else {
                openLoginScreen();
            }
        });
        sidebar.add(btnAuth);

        // Activer Accueil par défaut
        setActive(btnHome);

        return sidebar;
    }

    // ── Utilitaires ───────────────────────────────────────────────────────────

    private void updateAuthButton() {
        if (btnAuth != null) {
            btnAuth.setText(session.isLoggedIn() ? "Déconnexion" : "Connexion");
        }
    }

    private void setActive(Button btn) {
        if (activeButton != null) {
            activeButton.setBackground(Button.COLOR_INACTIVE_BG);
        }
        activeButton = btn;
        btn.setBackground(Button.COLOR_ACTIVE_BG);
    }

    private void showScreen(JPanel screen) {
        contentArea.removeAll();
        contentArea.add(screen, BorderLayout.CENTER);
        contentArea.revalidate();
        contentArea.repaint();
    }
}
