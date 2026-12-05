
package inventory.ui.components.details;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import inventory.feature.annotation.FormLabel;
import inventory.utils.FieldConstraints;

import java.awt.*;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class DetailsPanel<T> extends JPanel {

    private final JLabel titleLabel;
    private final JPanel detailsPanel;
    private FieldConstraints fieldConstraints = new FieldConstraints();

    private T object;
    public void setObject(T object) {
        this.object = object;
        refresh();
    }

    public T getObject() {
        return object;
    }

    public DetailsPanel(String title, T object) {
        setLayout(new BorderLayout(0, 16));
        setBackground(new Color(245, 247, 252));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        titleLabel = new JLabel(title);
        titleLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );
        titleLabel.setForeground(new Color(30, 40, 65));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(titleLabel, BorderLayout.WEST);

        detailsPanel = new JPanel(new GridBagLayout());
        detailsPanel.setBackground(Color.WHITE);
        detailsPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 238)),
                new EmptyBorder(20, 20, 20, 20)
            )
        );

        JScrollPane scrollPane = new JScrollPane(detailsPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.getVerticalScrollBar().setUnitIncrement(12);

        add(header, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setObject(object);
    }

    public void setTitle(String title) {
        titleLabel.setText(title);
    }

    // ── Récupérer les attributs ────────────────────────

    private List<Field> getAllFields(Class<?> type) {
        List<Field> fields = new ArrayList<>();

        while (type != null && type != Object.class) {
            for (Field field : type.getDeclaredFields()) {
                fields.add(field);
            }

            type = type.getSuperclass();
        }

        return fields;
    }

    // ── Récupérer le label de l'annotation ─────────────

    private String getFieldLabel(Field field) {

        FormLabel annotation = field.getAnnotation(FormLabel.class);

        if (annotation != null) {
            return annotation.value();
        }

        // Conversion camelCase en texte lisible
        return field.getName().replaceAll("([a-z])([A-Z])", "$1 $2");
    }

    // ── Formater les valeurs ───────────────────────────

    private String formatValue(Object value) {

        if (value == null) {
            return "Non renseigné";
        }

        if (value instanceof Date date) {
            return new SimpleDateFormat(
                "dd/MM/yyyy HH:mm"
            ).format(date);
        }

        if (value instanceof Enum<?> enumValue) {
            return enumValue.name();
        }

        return String.valueOf(value);
    }

    // ── Construire une cellule d'information ───────────

    private void addDetail(String label, String value, int index) {
        JPanel item = new JPanel();
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));
        item.setOpaque(false);
        item.setBorder(
            new EmptyBorder(12, 12, 12, 12)
        );

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl.setForeground(new Color(120, 130, 145));

        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 14));
        val.setForeground(new Color(35, 45, 65));

        item.add(lbl);
        item.add(Box.createVerticalStrut(7));
        item.add(val);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = index % 2;
        gbc.gridy = index / 2;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.insets = new Insets(3, 3, 3, 3);

        detailsPanel.add(item, gbc);
    }

     // ── Actualiser l'affichage ─────────────────────────

    public void refresh() {
        detailsPanel.removeAll();

        if (object == null) {
            JLabel empty = new JLabel("Aucune information disponible");
            empty.setFont(new Font("Segoe UI", Font.PLAIN, 14));

            detailsPanel.add(empty);
        } else {
            List<Field> fields = getAllFields(object.getClass());

            int index = 0;

            for (Field field : fields) {

                if (Modifier.isStatic(field.getModifiers())
                    || field.isSynthetic()
                    || Modifier.isTransient(field.getModifiers())) {
                    continue;
                }
                if (fieldConstraints.ignoreDisplayField(field)) {
                    continue;
                }

                try {
                    if (!field.trySetAccessible()) {
                        continue;
                    }

                    Object value = field.get(object);

                    addDetail(
                        getFieldLabel(field),
                        formatValue(value),
                        index++
                    );

                } catch (Exception e) {
                    System.err.println(
                        "Impossible de lire " + field.getName()
                    );
                }
            }
        }

        detailsPanel.revalidate();
        detailsPanel.repaint();
    }
}
