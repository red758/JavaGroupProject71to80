import javax.swing.*;
import java.awt.*;

public class BookIssueAndReturn extends JPanel {

    public BookIssueAndReturn() {
        setLayout(new BorderLayout(15, 15));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ================= 1. HEADER =================
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(30, 65, 175));
        header.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JLabel heading = new JLabel("  Book Circulation");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        header.add(heading);

        add(header, BorderLayout.NORTH);

        // ================= 2. CENTER CONTAINER =================
        JPanel centerContainer = new JPanel(new BorderLayout(15, 15));
        centerContainer.setBackground(Color.WHITE);
        centerContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- Top Search Panel ---
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel.setBackground(Color.WHITE);

        JLabel searchLabel = new JLabel("Search Member:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));
        
        JTextField searchText = new JTextField("MEM-204", 18);
        searchText.setFont(new Font("Arial", Font.PLAIN, 13));

        JButton searchButton = new JButton("🔍 Search");
        searchButton.setFont(new Font("Arial", Font.BOLD, 12));
        searchButton.setBackground(new Color(35, 100, 220));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);

        searchPanel.add(searchLabel);
        searchPanel.add(searchText);
        searchPanel.add(searchButton);

        centerContainer.add(searchPanel, BorderLayout.NORTH);

        // --- Middle Information Panel (Left Details + Right Checkmark Box) ---
        JPanel detailsPanel = new JPanel(new BorderLayout(20, 20));
        detailsPanel.setBackground(Color.WHITE);
        detailsPanel.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));

        // Info text grid
        JPanel infoGrid = new JPanel(new GridLayout(4, 2, 10, 15));
        infoGrid.setBackground(Color.WHITE);
        Font labelFont = new Font("Arial", Font.BOLD, 13);
        Font valueFont = new Font("Arial", Font.PLAIN, 13);

        JLabel lbl1 = new JLabel("Book Title :");
        lbl1.setFont(labelFont);
        JLabel val1 = new JLabel("Operating Systems");
        val1.setFont(valueFont);

        JLabel lbl2 = new JLabel("Member :");
        lbl2.setFont(labelFont);
        JLabel val2 = new JLabel("Siddharth Rao");
        val2.setFont(valueFont);

        JLabel lbl3 = new JLabel("Due Date :");
        lbl3.setFont(labelFont);
        JLabel val3 = new JLabel("05-12-2026");
        val3.setFont(valueFont);

        JLabel lbl4 = new JLabel("Status :");
        lbl4.setFont(labelFont);
        
        // Status Badge Panel
        JPanel statusBadgePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        statusBadgePanel.setBackground(Color.WHITE);
        JLabel statusVal = new JLabel(" Issued ");
        statusVal.setFont(new Font("Arial", Font.BOLD, 12));
        statusVal.setForeground(new Color(30, 90, 180));
        statusVal.setBackground(new Color(215, 235, 255));
        statusVal.setOpaque(true);
        statusBadgePanel.add(statusVal);

        infoGrid.add(lbl1); infoGrid.add(val1);
        infoGrid.add(lbl2); infoGrid.add(val2);
        infoGrid.add(lbl3); infoGrid.add(val3);
        infoGrid.add(lbl4); infoGrid.add(statusBadgePanel);

        detailsPanel.add(infoGrid, BorderLayout.CENTER);

        // Right side Checkmark Box matching mockup
        JPanel checkmarkBox = new JPanel();
        checkmarkBox.setLayout(new BoxLayout(checkmarkBox, BoxLayout.Y_AXIS));
        checkmarkBox.setBackground(new Color(235, 245, 255));
        checkmarkBox.setBorder(BorderFactory.createLineBorder(new Color(190, 210, 235), 2));
        checkmarkBox.setPreferredSize(new Dimension(130, 0));

        JLabel checkIcon = new JLabel("✓");
        checkIcon.setFont(new Font("Arial", Font.BOLD, 60));
        checkIcon.setForeground(new Color(30, 90, 210));
        checkIcon.setAlignmentX(Component.CENTER_ALIGNMENT);

        checkmarkBox.add(Box.createVerticalGlue());
        checkmarkBox.add(checkIcon);
        checkmarkBox.add(Box.createVerticalGlue());

        detailsPanel.add(checkmarkBox, BorderLayout.EAST);
        centerContainer.add(detailsPanel, BorderLayout.CENTER);

        add(centerContainer, BorderLayout.CENTER);

        // ================= 3. BOTTOM BUTTON PANEL =================
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        JButton issueBook = new JButton("✓ Issue Book");
        issueBook.setBackground(new Color(40, 150, 90)); // Green
        issueBook.setForeground(Color.WHITE);
        issueBook.setFont(new Font("Arial", Font.BOLD, 13));
        issueBook.setFocusPainted(false);

        JButton returnBook = new JButton("↻ Return Book");
        returnBook.setBackground(new Color(230, 110, 40)); // Orange
        returnBook.setForeground(Color.WHITE);
        returnBook.setFont(new Font("Arial", Font.BOLD, 13));
        returnBook.setFocusPainted(false);

        JButton fineDue = new JButton("✕ Fine Due");
        fineDue.setBackground(new Color(210, 40, 40)); // Red
        fineDue.setForeground(Color.WHITE);
        fineDue.setFont(new Font("Arial", Font.BOLD, 13));
        fineDue.setFocusPainted(false);

        buttonPanel.add(issueBook);
        buttonPanel.add(returnBook);
        buttonPanel.add(fineDue);

        add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        issueBook.addActionListener(e -> JOptionPane.showMessageDialog(this, "Book Issued Successfully!"));
        returnBook.addActionListener(e -> JOptionPane.showMessageDialog(this, "Book Returned Successfully!"));
        fineDue.addActionListener(e -> JOptionPane.showMessageDialog(this, "Fine Due Checked."));
    }
}