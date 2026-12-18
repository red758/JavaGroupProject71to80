import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DueDateAndRenewal extends JPanel implements ActionListener {
    JComboBox<String> cmbMember;
    JTextField txtBookTitle, txtNewDueDate, txtFineRate, txtCounter;
    JButton btnRenew, btnReset;

    public DueDateAndRenewal() {
        setLayout(new BorderLayout(15, 15));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ================= 1. HEADER =================
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(30, 65, 175));
        header.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JLabel heading = new JLabel("  Due Date & Renewal");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        header.add(heading);

        add(header, BorderLayout.NORTH);

        // ================= 2. CENTER CONTAINER (Form + Right Calendar Badge) =================
        JPanel centerPanel = new JPanel(new BorderLayout(20, 20));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- Form Fields Panel (Grid of 5 rows, 2 columns) ---
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 12));
        formPanel.setBackground(Color.WHITE);

        Font labelFont = new Font("Arial", Font.BOLD, 12);
        Font inputFont = new Font("Arial", Font.PLAIN, 13);

        JLabel lblMember = new JLabel("Member:");
        lblMember.setFont(labelFont);
        cmbMember = new JComboBox<>(new String[]{"Siddharth Rao", "Ananya Nair", "Rohan Kulkarni"});
        cmbMember.setFont(inputFont);

        JLabel lblBook = new JLabel("Book Title:");
        lblBook.setFont(labelFont);
        txtBookTitle = new JTextField("Operating Systems");
        txtBookTitle.setFont(inputFont);

        JLabel lblDate = new JLabel("New Due Date:");
        lblDate.setFont(labelFont);
        txtNewDueDate = new JTextField("19-12-2026");
        txtNewDueDate.setFont(inputFont);

        JLabel lblFine = new JLabel("Fine Rate/Day:");
        lblFine.setFont(labelFont);
        txtFineRate = new JTextField("₹ 10.00");
        txtFineRate.setFont(inputFont);

        JLabel lblCounter = new JLabel("Desk Counter:");
        lblCounter.setFont(labelFont);
        txtCounter = new JTextField("Circulation Desk 1");
        txtCounter.setFont(inputFont);

        formPanel.add(lblMember);
        formPanel.add(cmbMember);
        formPanel.add(lblBook);
        formPanel.add(txtBookTitle);
        formPanel.add(lblDate);
        formPanel.add(txtNewDueDate);
        formPanel.add(lblFine);
        formPanel.add(txtFineRate);
        formPanel.add(lblCounter);
        formPanel.add(txtCounter);

        centerPanel.add(formPanel, BorderLayout.CENTER);

        // --- Right Side Calendar Badge Card ---
        JPanel calendarCard = new JPanel();
        calendarCard.setLayout(new BoxLayout(calendarCard, BoxLayout.Y_AXIS));
        calendarCard.setBackground(new Color(235, 245, 255));
        calendarCard.setBorder(BorderFactory.createLineBorder(new Color(190, 210, 235), 2));
        calendarCard.setPreferredSize(new Dimension(130, 0));

        // Month & Year header inside calendar
        JPanel calHeader = new JPanel();
        calHeader.setBackground(new Color(30, 90, 210));
        calHeader.setMaximumSize(new Dimension(130, 35));
        
        JLabel monthLabel = new JLabel("DEC 2026");
        monthLabel.setFont(new Font("Arial", Font.BOLD, 12));
        monthLabel.setForeground(Color.WHITE);
        calHeader.add(monthLabel);

        // Day number
        JLabel dayLabel = new JLabel("19");
        dayLabel.setFont(new Font("Arial", Font.BOLD, 48));
        dayLabel.setForeground(new Color(30, 90, 210));
        dayLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        calendarCard.add(calHeader);
        calendarCard.add(Box.createVerticalStrut(25));
        calendarCard.add(dayLabel);
        calendarCard.add(Box.createVerticalGlue());

        centerPanel.add(calendarCard, BorderLayout.EAST);
        add(centerPanel, BorderLayout.CENTER);

        // ================= 3. BOTTOM BUTTON PANEL =================
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        btnRenew = new JButton("✓ Renew");
        btnReset = new JButton("Reset");

        btnRenew.setBackground(new Color(35, 100, 220));
        btnRenew.setForeground(Color.WHITE);
        btnRenew.setFont(new Font("Arial", Font.BOLD, 13));
        btnRenew.setFocusPainted(false);

        btnReset.setBackground(new Color(210, 40, 40));
        btnReset.setForeground(Color.WHITE);
        btnReset.setFont(new Font("Arial", Font.BOLD, 13));
        btnReset.setFocusPainted(false);

        btnRenew.addActionListener(this);
        btnReset.addActionListener(this);

        buttonPanel.add(btnRenew);
        buttonPanel.add(btnReset);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRenew) {
            JOptionPane.showMessageDialog(this, "Book renewal processed successfully!");
        } else if (e.getSource() == btnReset) {
            txtNewDueDate.setText("");
            txtFineRate.setText("");
        }
    }
}