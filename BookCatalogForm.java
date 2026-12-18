import javax.swing.*;
import java.awt.*;

public class BookCatalogForm extends JPanel {

    public BookCatalogForm() {
        setLayout(new BorderLayout(15, 15));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ================= 1. HEADER =================
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(30, 65, 175));
        header.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JLabel heading = new JLabel("  Book Catalog Entry");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        header.add(heading);

        add(header, BorderLayout.NORTH);

        // ================= 2. CENTER CONTAINER (Form + Right Card) =================
        JPanel centerPanel = new JPanel(new BorderLayout(20, 20));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- Form Fields Panel (Grid of 6 rows, 2 columns) ---
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 12));
        formPanel.setBackground(Color.WHITE);

        Font labelFont = new Font("Arial", Font.BOLD, 12);
        Font inputFont = new Font("Arial", Font.PLAIN, 13);

        JLabel lblTitle = new JLabel("Book Title:");
        lblTitle.setFont(labelFont);
        JTextField txtTitle = new JTextField("Clean Code");
        txtTitle.setFont(inputFont);

        JLabel lblAuthor = new JLabel("Author:");
        lblAuthor.setFont(labelFont);
        JTextField txtAuthor = new JTextField("Robert C. Martin");
        txtAuthor.setFont(inputFont);

        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setFont(labelFont);
        JComboBox<String> cmbCategory = new JComboBox<>(new String[]{
            "Computer Science", "Mathematics", "Science", "Literature"
        });
        cmbCategory.setFont(inputFont);

        JLabel lblIsbn = new JLabel("ISBN Code:");
        lblIsbn.setFont(labelFont);
        JTextField txtIsbn = new JTextField("978-0132350884");
        txtIsbn.setFont(inputFont);

        JLabel lblCopies = new JLabel("Copies:");
        lblCopies.setFont(labelFont);
        JTextField txtCopies = new JTextField("8");
        txtCopies.setFont(inputFont);

        JLabel lblRack = new JLabel("Rack No.:");
        lblRack.setFont(labelFont);
        JTextField txtRack = new JTextField("CS-R04");
        txtRack.setFont(inputFont);

        formPanel.add(lblTitle);
        formPanel.add(txtTitle);
        formPanel.add(lblAuthor);
        formPanel.add(txtAuthor);
        formPanel.add(lblCategory);
        formPanel.add(cmbCategory);
        formPanel.add(lblIsbn);
        formPanel.add(txtIsbn);
        formPanel.add(lblCopies);
        formPanel.add(txtCopies);
        formPanel.add(lblRack);
        formPanel.add(txtRack);

        centerPanel.add(formPanel, BorderLayout.CENTER);

        // --- Right Side Decorative Book Panel ---
        JPanel bookPanel = new JPanel();
        bookPanel.setLayout(new BoxLayout(bookPanel, BoxLayout.Y_AXIS));
        bookPanel.setBackground(new Color(235, 245, 255));
        bookPanel.setBorder(BorderFactory.createLineBorder(new Color(190, 210, 235), 2));
        bookPanel.setPreferredSize(new Dimension(140, 0));

        JLabel icon = new JLabel("📖"); // Clean emoji icon matching the mockup illustration concept
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel text = new JLabel("BOOK");
        text.setFont(new Font("Arial", Font.BOLD, 14));
        text.setForeground(new Color(30, 90, 210));
        text.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel inventory1 = new JLabel("NEW BOOK");
        inventory1.setFont(new Font("Arial", Font.BOLD, 12));
        inventory1.setForeground(new Color(60, 60, 60));
        inventory1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel inventory2 = new JLabel("INVENTORY");
        inventory2.setFont(new Font("Arial", Font.BOLD, 12));
        inventory2.setForeground(new Color(60, 60, 60));
        inventory2.setAlignmentX(Component.CENTER_ALIGNMENT);

        bookPanel.add(Box.createVerticalGlue());
        bookPanel.add(icon);
        bookPanel.add(Box.createVerticalStrut(10));
        bookPanel.add(text);
        bookPanel.add(Box.createVerticalStrut(10));
        bookPanel.add(inventory1);
        bookPanel.add(inventory2);
        bookPanel.add(Box.createVerticalGlue());

        centerPanel.add(bookPanel, BorderLayout.EAST);
        add(centerPanel, BorderLayout.CENTER);

        // ================= 3. BOTTOM BUTTON PANEL =================
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        JButton btnAdd = new JButton("+ Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnReset = new JButton("Reset");

        btnAdd.setBackground(new Color(35, 100, 220));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Arial", Font.BOLD, 13));
        btnAdd.setFocusPainted(false);

        btnUpdate.setBackground(new Color(15, 150, 125));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFont(new Font("Arial", Font.BOLD, 13));
        btnUpdate.setFocusPainted(false);

        btnReset.setBackground(new Color(210, 40, 40));
        btnReset.setForeground(Color.WHITE);
        btnReset.setFont(new Font("Arial", Font.BOLD, 13));
        btnReset.setFocusPainted(false);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnReset);

        add(buttonPanel, BorderLayout.SOUTH);

        // ================= 4. BUTTON ACTIONS =================
        btnAdd.addActionListener(e -> JOptionPane.showMessageDialog(this, "Book added successfully!"));
        btnUpdate.addActionListener(e -> JOptionPane.showMessageDialog(this, "Book updated successfully!"));
        btnReset.addActionListener(e -> {
            txtTitle.setText("");
            txtAuthor.setText("");
            cmbCategory.setSelectedIndex(0);
            txtIsbn.setText("");
            txtCopies.setText("");
            txtRack.setText("");
        });
    }
}