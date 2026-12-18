import javax.swing.*;
import java.awt.*;

public class FineSummary {

    public static JPanel createFineSummaryPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ================= 1. HEADER =================
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(30, 65, 175));
        header.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JLabel title = new JLabel("  ★ Issued & Fine Summary");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        header.add(title);

        mainPanel.add(header, BorderLayout.NORTH);

        // ================= 2. CENTER CONTENT CONTAINER =================
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);

        // --- Left Side: Top Readers Badge ---
        JPanel leftBadge = new JPanel();
        leftBadge.setLayout(new BoxLayout(leftBadge, BoxLayout.Y_AXIS));
        leftBadge.setBackground(Color.WHITE);
        
        JLabel starIcon = new JLabel("★");
        starIcon.setFont(new Font("Arial", Font.BOLD, 45));
        starIcon.setForeground(new Color(245, 165, 20)); // Gold/Orange star
        starIcon.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel badgeText1 = new JLabel("Top Readers");
        badgeText1.setFont(new Font("Arial", Font.BOLD, 12));
        badgeText1.setForeground(Color.DARK_GRAY);
        badgeText1.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel badgeText2 = new JLabel("& Circulation");
        badgeText2.setFont(new Font("Arial", Font.BOLD, 12));
        badgeText2.setForeground(Color.DARK_GRAY);
        badgeText2.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        leftBadge.add(starIcon);
        leftBadge.add(Box.createVerticalStrut(5));
        leftBadge.add(badgeText1);
        leftBadge.add(badgeText2);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        centerPanel.add(leftBadge, gbc);

        // --- Middle: Active Borrowers & Fines List Panel ---
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(Color.WHITE);
        
        // Using TitledBorder to create the box with a border title matching mockup
        listPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1), 
            "Active Borrowers & Fines", 
            javax.swing.border.TitledBorder.LEFT, 
            javax.swing.border.TitledBorder.TOP, 
            new Font("Arial", Font.BOLD, 13), 
            Color.DARK_GRAY
        ));

        Font listFont = new Font("Arial", Font.PLAIN, 12);

        JLabel item1 = new JLabel("1. Siddharth Rao — Operating Systems (Due: 05-12-2026)");
        item1.setFont(listFont);
        JLabel item2 = new JLabel("2. Ananya Nair — Database Internals (Due: 08-12-2026)");
        item2.setFont(listFont);
        JLabel item3 = new JLabel("3. Rohan Kulkarni — Computer Networks (Fine: ₹ 30.00)");
        item3.setFont(listFont);
        item3.setForeground(new Color(190, 30, 30)); // Red highlight for fine

        listPanel.add(Box.createVerticalStrut(8));
        listPanel.add(item1);
        listPanel.add(Box.createVerticalStrut(8));
        listPanel.add(item2);
        listPanel.add(Box.createVerticalStrut(8));
        listPanel.add(item3);
        listPanel.add(Box.createVerticalStrut(8));

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centerPanel.add(listPanel, gbc);

        // --- Right Side: View Report Button ---
        JButton viewReportBtn = new JButton("📊 View Report");
        viewReportBtn.setBackground(new Color(35, 100, 220));
        viewReportBtn.setForeground(Color.WHITE);
        viewReportBtn.setFont(new Font("Arial", Font.BOLD, 12));
        viewReportBtn.setFocusPainted(false);
        viewReportBtn.setPreferredSize(new Dimension(130, 35));

        gbc.gridx = 2;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        centerPanel.add(viewReportBtn, gbc);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Action
        viewReportBtn.addActionListener(e -> JOptionPane.showMessageDialog(mainPanel, "Opening Detailed Report..."));

        return mainPanel;
    }
}