import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentRegistrationSystem extends JFrame {
    private JTextField nameField, ageField, phoneField;
    private JComboBox<String> deptComboBox;
    private JRadioButton maleBtn, femaleBtn, otherBtn;
    private JCheckBox hobbySports, hobbyMusic, hobbyReading, hobbyTravel;
    private JTable table;
    private DefaultTableModel tableModel;

    public StudentRegistrationSystem() {
        setTitle("Student Registration System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));

        formPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        formPanel.add(ageField);

        formPanel.add(new JLabel("Phone Number:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Department:"));
        String[] departments = {
            "Computer Science", "Information Technology", "Electronics",
            "Mechanical", "Civil", "Electrical", "Business",
            "Economics", "Mathematics", "Physics", "Chemistry", "Biology"
        };
        deptComboBox = new JComboBox<>(departments);
        formPanel.add(deptComboBox);

        formPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel();
        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        otherBtn = new JRadioButton("Other");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);
        genderGroup.add(otherBtn);
        genderPanel.add(maleBtn);
        genderPanel.add(femaleBtn);
        genderPanel.add(otherBtn);
        formPanel.add(genderPanel);

        formPanel.add(new JLabel("Hobbies:"));
        JPanel hobbyPanel = new JPanel();
        hobbySports = new JCheckBox("Sports");
        hobbyMusic = new JCheckBox("Music");
        hobbyReading = new JCheckBox("Reading");
        hobbyTravel = new JCheckBox("Travel");
        hobbyPanel.add(hobbySports);
        hobbyPanel.add(hobbyMusic);
        hobbyPanel.add(hobbyReading);
        hobbyPanel.add(hobbyTravel);
        formPanel.add(hobbyPanel);

        JButton submitBtn = new JButton("Register");
        formPanel.add(submitBtn);

        add(formPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{
            "Name", "Age", "Phone", "Department", "Gender", "Hobbies"
        }, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerStudent();
            }
        });
    }

    private void registerStudent() {
        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String phone = phoneField.getText().trim();
        String department = (String) deptComboBox.getSelectedItem();
        String gender = maleBtn.isSelected() ? "Male" :
                        femaleBtn.isSelected() ? "Female" :
                        otherBtn.isSelected() ? "Other" : "";

        StringBuilder hobbies = new StringBuilder();
        if (hobbySports.isSelected()) hobbies.append("Sports ");
        if (hobbyMusic.isSelected()) hobbies.append("Music ");
        if (hobbyReading.isSelected()) hobbies.append("Reading ");
        if (hobbyTravel.isSelected()) hobbies.append("Travel ");

        if (name.isEmpty() || ageText.isEmpty() || phone.isEmpty() || gender.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields!");
            return;
        }

        try {
            int age = Integer.parseInt(ageText);
            if (age < 16 || age > 100) {
                JOptionPane.showMessageDialog(this, "Age must be between 16 and 100.");
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a number.");
            return;
        }

        tableModel.addRow(new Object[]{name, ageText, phone, department, gender, hobbies.toString()});

        nameField.setText("");
        ageField.setText("");
        phoneField.setText("");
        gender = "";
        hobbySports.setSelected(false);
        hobbyMusic.setSelected(false);
        hobbyReading.setSelected(false);
        hobbyTravel.setSelected(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentRegistrationSystem().setVisible(true);
        });
    }
}
