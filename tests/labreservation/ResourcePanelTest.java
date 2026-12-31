package labreservation;

import javax.swing.*;

public class ResourcePanelTest {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ResourceManager manager = new ResourceManager();

            manager.addResource(new Laboratory("L01", "Computer Lab", "Block A", 40, "Computer"));
            manager.addResource(new Equipment("E01", "Projector", "Block B", "Display", "Good"));

            JFrame frame = new JFrame("Resource Catalogue Test");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 500);
            frame.setLocationRelativeTo(null);
            frame.add(new ResourcePanel(manager));
            frame.setVisible(true);
        });
    }
}