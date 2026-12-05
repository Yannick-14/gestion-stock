package inventory.ui.screen;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import inventory.feature.repository.repositories.OrganizationRepository;
import inventory.models.Organization;
import inventory.ui.components.details.DetailsPanel;

import java.awt.*;

public class OrganizationScreen extends AbstractFormScreen<Organization> {
    // Repository
    private final OrganizationRepository organizationRepository = new OrganizationRepository();

    private String currentMethod = "about";
    protected Organization actualOrganization;
    protected void setActualOrg(Organization org) { actualOrganization = org; }
    protected Organization getActualorg() { return actualOrganization; }

    public OrganizationScreen() throws Exception {
        super("Gestion d'organisation", new Organization());
        Organization currentOrganization = organizationRepository.getCurrentOrganization();
        if (currentOrganization == null) {
            this.currentMethod = "insert";
        }
        setActualOrg(currentOrganization);
        initializeMethod();
    }

    private void buildOrganizationInfo(Organization org) {
        DetailsPanel<Organization> uiDetailOrg = new DetailsPanel<>("Information de l'organisation", org);
        contentPanel.add(uiDetailOrg, BorderLayout.CENTER);
    }

    private void initializeMethod() throws Exception {
        switch (currentMethod) {
            case "insert":
                break;

            default:
                buildOrganizationInfo(getActualorg());
                break;
        }
    }
}
