import javax.swing.*;
import java.awt.*;

public class LibraryDashboard {

    // This returns your statistics & welcome panel as a JPanel so MainApp can display it
    public static JPanel createDashboardPanel() {
        JPanel dashboardContainer = new JPanel(new BorderLayout(10, 10));
        dashboardContainer.setBackground(Color.WHITE);
        dashboardContainer.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Welcome Panel
        JPanel welcome = new JPanel();
        welcome.setBackground(new Color(210, 235, 250));
        welcome.setLayout(new GridLayout(2, 1));

        JLabel heading = new JLabel("Expand Your Knowledge", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel subtitle = new JLabel("Smart circulation, member tracking & fine management", JLabel.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        welcome.add(heading);
        welcome.add(subtitle);
        dashboardContainer.add(welcome, BorderLayout.NORTH);

        // Statistics Panel
        JPanel stats = new JPanel();
        stats.setBackground(Color.WHITE);
        stats.setLayout(new GridLayout(1, 4, 15, 15));

        stats.add(createCard("Total Books", "1,240", new Color(190, 220, 255)));
        stats.add(createCard("Active Members", "385", new Color(190, 245, 210)));
        stats.add(createCard("Issued Books", "94", new Color(255, 215, 175)));
        stats.add(createCard("Overdue", "12", new Color(230, 205, 250)));

        dashboardContainer.add(stats, BorderLayout.CENTER);

        return dashboardContainer;
    }

    // Method to create statistics cards (kept exactly as yours)
    public static JPanel createCard(String name, String number, Color color) {
        JPanel p = new JPanel();
        p.setBackground(color);
        p.setLayout(new GridLayout(2, 1));

        JLabel l1 = new JLabel(name, JLabel.CENTER);
        JLabel l2 = new JLabel(number, JLabel.CENTER);

        l1.setFont(new Font("Arial", Font.BOLD, 14));
        l2.setFont(new Font("Arial", Font.BOLD, 30));

        p.add(l1);
        p.add(l2);

        return p;
    }
}