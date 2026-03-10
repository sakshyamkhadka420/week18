import javax.swing.*;

public class ValidationDemo extends JFrame {
    private JTextField nameField, ageField, phoneField;
    private JButton validateBtn;

    public ValidationDemo() {
        setTitle("Validation Demo");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new java.awt.GridLayout(4, 2, 10, 10));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Age:"));
        ageField = new JTextField();
        add(ageField);

        add(new JLabel("Phone:"));
        phoneField = new JTextField();
        add(phoneField);

        validateBtn = new JButton("Validate");
        add(validateBtn);

        validateBtn.addActionListener(e -> validateInputs());
    }

    private void validateInputs() {
        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String phone = phoneField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name cannot be empty.");
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a number.");
            return;
        }

        if (age < 16 || age > 100) {
            JOptionPane.showMessageDialog(this, "Age must be between 16 and 100.");
            return;
        }

        if (!phone.matches("\\d{7,10}")) {
            JOptionPane.showMessageDialog(this, "Phone number must contain only digits (7–10 digits).");
            return;
        }

        JOptionPane.showMessageDialog(this, "All inputs are valid!");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ValidationDemo().setVisible(true));
    }
}
