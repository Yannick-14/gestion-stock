package inventory.ui.screen;

import inventory.feature.applicationService.Session;
import inventory.feature.repository.repositories.OrganizationRepository;
import inventory.models.Organization;
import inventory.models.Users;
import inventory.ui.components.details.DetailsPanel;
import inventory.ui.components.fields.FieldSelect;
import inventory.ui.components.screen.ErrorNotFoundUser;

import javax.swing.*;
import java.awt.*;

public class OrganizationScreen extends AbstractFormScreen<Organization> {
    private final OrganizationRepository organizationRepository = new OrganizationRepository();
    private final Session session = new Session();

    private String currentMethod = "about";
    protected Organization actualOrganization;
    protected void setActualOrg(Organization org) { actualOrganization = org; }
    protected Organization getActualorg() { return actualOrganization; }

    public OrganizationScreen() throws Exception {
        super("Gestion d'organisation", new Organization());
        reloadScreen();
    }

    /**
     * Recharge l'écran en re-vérifiant l'organisation de l'utilisateur courant :
     * affiche la carte d'information si une organisation existe, sinon le formulaire.
     */
    public void reloadScreen() {
        if (!session.isLoggedIn()) {
            contentPanel.removeAll();
            ErrorNotFoundUser errorScreen = new ErrorNotFoundUser(
                "Connectez-vous à un compte pour accéder à la configuration de votre organisation."
            );
            contentPanel.add(errorScreen, BorderLayout.CENTER);
            contentPanel.revalidate();
            contentPanel.repaint();
            return;
        }

        Organization currentOrganization = organizationRepository.getCurrentOrganization();
        if (currentOrganization == null) {
            this.currentMethod = "insert";
        } else {
            this.currentMethod = "about";
        }
        setActualOrg(currentOrganization);
        initializeMethod();
    }

    private void buildOrganizationInfo(Organization org) {
        contentPanel.removeAll();
        DetailsPanel<Organization> uiDetailOrg = new DetailsPanel<>("Information de l'organisation", org);
        contentPanel.add(uiDetailOrg, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void initializeMethod() {
        contentPanel.removeAll();
        switch (currentMethod) {
            case "insert":
                preselectCurrentUser();
                contentPanel.add(formScrollPane, BorderLayout.CENTER);
                break;

            default:
                buildOrganizationInfo(getActualorg());
                break;
        }
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void preselectCurrentUser() {
        if (!session.isLoggedIn()) return;
        int currentUserId = session.getCurrentUserId();
        JPanel comp = form.getFieldComponent("ownerUser");
        if (comp instanceof FieldSelect<?> select) {
            JComboBox<?> combo = select.getComboBox();
            for (int i = 0; i < combo.getItemCount(); i++) {
                if (combo.getItemAt(i) instanceof Users u && u.getId() == currentUserId) {
                    combo.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    @Override
    protected void afterSave(Organization saved) {
        reloadScreen();
    }
}
