import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ScrollPaneDemo extends JFrame {
    public ScrollPaneDemo() {
        setTitle("ScrollPane Demo");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columns = {"ID", "Name"};
        Object[][] data = new Object[50][2];
        for (int i = 0; i < 50; i++) {
            data[i][0] = i + 1;
            data[i][1] = "Student " + (i + 1);
        }

        DefaultTableModel model = new DefaultTableModel(data, columns);
        JTable table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ScrollPaneDemo().setVisible(true));
    }
}