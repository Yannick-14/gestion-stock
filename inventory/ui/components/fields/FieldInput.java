package inventory.ui.components.fields;

import inventory.ui.components.button.Button;
import inventory.ui.components.button.Button.Style;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.text.JTextComponent;
import java.awt.*;

/**
 * Champ de saisie textuelle avec label.
 * Supporte le mode mot de passe (texte masqué) et le mode textarea (multi-ligne avec scroll).
 */
public class FieldInput extends JPanel {

    private final JLabel label;
    private final JTextComponent textField;
    private final boolean passwordMode;

    public FieldInput(String labelText) {
        this(labelText, "", false, false, 32);
    }

    public FieldInput(String labelText, String defaultValue) {
        this(labelText, defaultValue, false, false, 32);
    }

    /** @param passwordMode true pour masquer la saisie (mot de passe) */
    public FieldInput(String labelText, boolean passwordMode) {
        this(labelText, "", passwordMode, false, 32);
    }

    /** @param textareaMode true pour afficher une zone multi-ligne avec scroll */
    public FieldInput(String labelText, boolean passwordMode, boolean textareaMode, int fieldHeight) {
        this(labelText, "", passwordMode, textareaMode, fieldHeight);
    }

    private FieldInput(String labelText, String defaultValue, boolean passwordMode, boolean textareaMode, int fieldHeight) {
        this.passwordMode = passwordMode;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);

        // Label
        label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(label);
        add(Box.createVerticalStrut(5));

        if (textareaMode && !passwordMode) {
            JTextArea area = new JTextArea(defaultValue);
            area.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            area.setLineWrap(true);
            area.setWrapStyleWord(true);
            area.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
            this.textField = area;

            JScrollPane scrollPane = wrapWithScroll(area, fieldHeight);
            add(scrollPane);
        } else {
            JTextField singleField = passwordMode ? new JPasswordField(defaultValue) : new JTextField(defaultValue);
            singleField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            singleField.setMaximumSize(new Dimension(400, 32));
            singleField.setPreferredSize(new Dimension(350, 32));
            singleField.setMinimumSize(new Dimension(250, 32));
            singleField.setAlignmentX(Component.LEFT_ALIGNMENT);
            singleField.setBorder(new CompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
            ));
            this.textField = singleField;
            add(singleField);
        }

        if (passwordMode) {
            Button visible = new Button("Afficher", Style.SECONDARY);
            add(visible);
        }
        setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
    }

    /** Enveloppe un composant de champ dans un JScrollPane avec hauteur augmentée. */
    public static JScrollPane wrapWithScroll(Component component, int height) {
        int h = Math.max(height, 60);
        JScrollPane scrollPane = new JScrollPane(component);
        scrollPane.setPreferredSize(new Dimension(350, h));
        scrollPane.setMaximumSize(new Dimension(400, h + 20));
        scrollPane.setMinimumSize(new Dimension(250, Math.min(h, 80)));
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(12);
        return scrollPane;
    }

    /**
     * Retourne le texte saisi.
     * En mode password, utilise getPassword() pour éviter le warning de sécurité.
     */
    public String getText() {
        if (passwordMode && textField instanceof JPasswordField) {
            return new String(((JPasswordField) textField).getPassword());
        }
        return textField.getText();
    }

    public void setText(String text) {
        textField.setText(text);
    }

    public JTextComponent getTextField() {
        return textField;
    }
}
