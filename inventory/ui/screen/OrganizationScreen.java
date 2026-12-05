package inventory.ui.screen;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import inventory.models.Agence;
import inventory.ui.components.button.Button;

import java.util.List;
import java.awt.*;

public class OrganizationScreen extends AbstractFormScreen<Agence> {
    private String currentMethod;

    public OrganizationScreen(String method) throws Exception {
        super("Gestion d'organisation", new Agence());
        this.currentMethod =  method;
        initializeMethod();
    }

    private void buildInsertOrganization() {
        setActions(List.of(new FormAction(
            "Creer l'organisation",
            Button.Style.PRIMARY,
            e -> saveData()
        )));
    }

    private void buildOrganizationInfo() {
        contentPanel.removeAll();

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);

        JLabel title = new JLabel("Information de l'organisation");
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );
        infoPanel.add(title);
        infoPanel.add(Box.createVerticalStrut(10));
        panel.add(infoPanel);

        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();

    }

    private void initializeMethod() throws Exception {
        switch (currentMethod) {
            case "insert":
                buildInsertOrganization();
                break;
        
            default:
                buildOrganizationInfo();
                break;
        }
    }

    // private void buildFormInsertOrganization() {
    //     super("Insertion d'article", new Agence());
    // }
}
