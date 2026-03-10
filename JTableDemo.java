import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class JTableDemo extends JFrame {
    public JTableDemo() {
        setTitle("JTable Demo");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columns = {"ID", "Name", "Age", "Phone", "Department", "Gender"};
        Object[][] data = {
            {1, "Alice", 20, "9812345678", "CS", "Female"},
            {2, "Bob", 22, "9801234567", "IT", "Male"}
        };

        DefaultTableModel model = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JButton checkBtn = new JButton("Check Selected");
        checkBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                Object selectedName = table.getValueAt(selectedRow, 1);
                JOptionPane.showMessageDialog(this, "Selected Student: " + selectedName);
            }
        });
        add(checkBtn, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JTableDemo().setVisible(true));
    }
}