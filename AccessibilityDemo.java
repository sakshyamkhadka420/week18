import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class AccessibilityDemo extends JFrame {
    public AccessibilityDemo() {
        setTitle("Accessibility Demo");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton saveBtn = new JButton("Save");
        saveBtn.setMnemonic(KeyEvent.VK_S); // press Alt+S
        saveBtn.setToolTipText("Click to save student record");

        add(saveBtn);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AccessibilityDemo().setVisible(true));
    }
}