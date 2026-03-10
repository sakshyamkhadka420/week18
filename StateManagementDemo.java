import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class StateManagementDemo extends JFrame {
    private JTextField nameField, ageField, phoneField;
    private JButton submitBtn;

    public StateManagementDemo() {
        setTitle("State Management Demo");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Age:"));
        ageField = new JTextField();
        add(ageField);

        add(new JLabel("Phone:"));
        phoneField = new JTextField();
        add(phoneField);

        submitBtn = new JButton("Submit");
        submitBtn.setEnabled(false);
        add(submitBtn);

        DocumentListener listener = new DocumentListener() {
            private void updateState() {
                boolean filled = !nameField.getText().trim().isEmpty()
                        && !ageField.getText().trim().isEmpty()
                        && !phoneField.getText().trim().isEmpty();
                submitBtn.setEnabled(filled);
            }
            public void insertUpdate(DocumentEvent e) { updateState(); }
            public void removeUpdate(DocumentEvent e) { updateState(); }
            public void changedUpdate(DocumentEvent e) { updateState(); }
        };

        nameField.getDocument().addDocumentListener(listener);
        ageField.getDocument().addDocumentListener(listener);
        phoneField.getDocument().addDocumentListener(listener);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StateManagementDemo().setVisible(true));
    }
}