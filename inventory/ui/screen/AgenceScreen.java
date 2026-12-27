package inventory.ui.screen;

import inventory.feature.applicationService.Session;
import inventory.feature.repository.repositories.OrganizationRepository;
import inventory.models.Agence;
import inventory.models.Organization;
import inventory.models.Users;
import inventory.ui.components.button.Button;
import inventory.ui.components.button.Button.Style;
import inventory.ui.components.details.DetailsPanel;
import inventory.ui.components.fields.FieldSelect;
import inventory.ui.components.screen.ErrorNotFoundUser;
import inventory.ui.components.table.PanelList;
import inventory.ui.components.table.TableFilter;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class AgenceScreen extends AbstractFormScreen<Agence> {

    private final Session session = new Session();
    private final OrganizationRepository organizationRepository = new OrganizationRepository();

    private JPanel listViewPanel;
    private PanelList<Agence> agencesList;

    public AgenceScreen() throws Exception {
        super("Gestion des agences", new Agence());

        setActions(List.of(
            new FormAction("Annuler", Button.Style.SECONDARY, e -> goBack())
        ));

        intializeUI();
    }

    public void intializeUI() throws Exception {
        buildListView();
        showListView();
    }

    private void buildListView() {
        listViewPanel = new JPanel(new BorderLayout(0, 12));
        listViewPanel.setOpaque(false);
        listViewPanel.setBorder(BorderFactory.createEmptyBorder(8, 20, 20, 20));

        if (!session.isLoggedIn()) {
            ErrorNotFoundUser errorScreen = new ErrorNotFoundUser(
                "Connectez-vous à un compte pour accéder à la gestion des agences."
            );
            listViewPanel.add(errorScreen, BorderLayout.CENTER);
            agencesList = null;
            return;
        }

        // Barre d'action en haut : bouton d'ajout d'agence
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        topBar.setOpaque(false);

        Button btnAddAgence = new Button("+ Ajouter une agence", Style.PRIMARY);
        btnAddAgence.addActionListener(e -> buildFormAddAgence());
        topBar.add(btnAddAgence);

        listViewPanel.add(topBar, BorderLayout.NORTH);

        List<TableFilter> filters = List.of(
            new TableFilter("nameAgence", "Nom"),
            new TableFilter("location", "Adresse")
        );
        agencesList = new PanelList<>(new Agence(), loadAgences(), filters);
        agencesList.setOnRowDoubleClick(agence -> showDetailsAgence(agence));
        listViewPanel.add(agencesList, BorderLayout.CENTER);
    }

    public void showDetailsAgence(Object item) {
        if (item == null) return;

        String title;
        JPanel detailsPanel;

        if (item instanceof Agence agence) {
            title = "Détails de l'agence"
                + (agence.getNameAgence() != null && !agence.getNameAgence().isBlank()
                    ? " : " + agence.getNameAgence()
                    : "");
            detailsPanel = new DetailsPanel<>(title, agence);
        } else if (item instanceof Organization org) {
            title = "Détails de l'organisation"
                + (org.getNameOrganization() != null && !org.getNameOrganization().isBlank()
                    ? " : " + org.getNameOrganization()
                    : "");
            detailsPanel = new DetailsPanel<>(title, org);
        } else {
            return;
        }

        JPanel detailContainer = new JPanel(new BorderLayout(0, 12));
        detailContainer.setOpaque(false);

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 8));
        topBar.setOpaque(false);

        Button btnBack = new Button("← Retour à la liste", Style.SECONDARY);
        btnBack.addActionListener(e -> goBack());
        topBar.add(btnBack);

        detailContainer.add(topBar, BorderLayout.NORTH);
        detailContainer.add(detailsPanel, BorderLayout.CENTER);

        contentPanel.removeAll();
        contentPanel.add(detailContainer, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    public void buildFormAddAgence() {
        resetForm();
        preselectDefaults();
        contentPanel.removeAll();
        contentPanel.add(formScrollPane, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void goBack() {
        resetForm();
        showListView();
    }

    private void showListView() {
        if (!session.isLoggedIn() || agencesList == null) {
            buildListView();
        } else {
            refreshAgencesList();
        }
        contentPanel.removeAll();
        contentPanel.add(listViewPanel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void refreshAgencesList() {
        if (agencesList != null) {
            agencesList.setData(loadAgences());
        }
    }

    private List<Agence> loadAgences() {
        try {
            List<Agence> list = crud.findAllData(new Agence());
            if (list == null) return new ArrayList<>();
            // Afficher les agences les plus récemment ajoutées en haut de la liste
            list.sort((a, b) -> Integer.compare(b.getId(), a.getId()));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private void preselectDefaults() {
        if (session.isLoggedIn()) {
            int currentUserId = session.getCurrentUserId();
            selectInField("ownerUser", item -> item instanceof Users u && u.getId() == currentUserId);
        }

        Organization currentOrg = organizationRepository.getCurrentOrganization();
        if (currentOrg != null) {
            selectInField("ownerOrganization", item -> item instanceof Organization o && o.getId() == currentOrg.getId());
        }
    }

    private void selectInField(String fieldName, Predicate<Object> matcher) {
        JPanel comp = form.getFieldComponent(fieldName);
        if (comp instanceof FieldSelect<?> select) {
            JComboBox<?> combo = select.getComboBox();
            for (int i = 0; i < combo.getItemCount(); i++) {
                if (matcher.test(combo.getItemAt(i))) {
                    combo.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    @Override
    protected void afterSave(Agence saved) {
        showListView();
    }
}
