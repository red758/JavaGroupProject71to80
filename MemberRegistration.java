import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MemberRegistration extends JPanel implements ActionListener {
    JTextField txtName, txtEmail, txtPhone, txtIdCard;
    JComboBox<String> cmbMembership, cmbDepartment;
    JButton btnRegister, btnReset;

    public MemberRegistration() {
        setLayout(new BorderLayout(15, 15));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ================= 1. HEADER =================
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(30, 65, 175));
        header.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JLabel heading = new JLabel("  Member Registration");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        header.add(heading);

        add(header, BorderLayout.NORTH);

        // ================= 2. CENTER CONTAINER (Form + Right Avatar Card) =================
        JPanel centerPanel = new JPanel(new BorderLayout(20, 20));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- Form Fields Panel (Grid of 6 rows, 2 columns) ---
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 12));
        formPanel.setBackground(Color.WHITE);

        Font labelFont = new Font("Arial", Font.BOLD, 12);
        Font inputFont = new Font("Arial", Font.PLAIN, 13);

        JLabel lblName = new JLabel("Name:");
        lblName.setFont(labelFont);
        txtName = new JTextField("Ananya Nair");
        txtName.setFont(inputFont);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setFont(labelFont);
        txtEmail = new JTextField("ananya@lib.edu");
        txtEmail.setFont(inputFont);

        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setFont(labelFont);
        txtPhone = new JTextField("9820451120");
        txtPhone.setFont(inputFont);

        JLabel lblMembership = new JLabel("Membership:");
        lblMembership.setFont(labelFont);
        cmbMembership = new JComboBox<>(new String[]{"Student Annual", "Student Lifetime", "Faculty"});
        cmbMembership.setFont(inputFont);

        JLabel lblDept = new JLabel("Department:");
        lblDept.setFont(labelFont);
        cmbDepartment = new JComboBox<>(new String[]{"Computer Engg.", "Information Tech.", "Electronics", "Mechanical"});
        cmbDepartment.setFont(inputFont);

        JLabel lblIdCard = new JLabel("ID Card:");
        lblIdCard.setFont(labelFont);
        
        // Panel for ID Card file chooser simulation
        JPanel idPanel = new JPanel(new BorderLayout(5, 0));
        idPanel.setBackground(Color.WHITE);
        JButton btnBrowse = new JButton("Choose File");
        btnBrowse.setFont(new Font("Arial", Font.PLAIN, 11));
        txtIdCard = new JTextField("photo.jpg");
        txtIdCard.setFont(inputFont);
        idPanel.add(btnBrowse, BorderLayout.WEST);
        idPanel.add(txtIdCard, BorderLayout.CENTER);

        formPanel.add(lblName);
        formPanel.add(txtName);
        formPanel.add(lblEmail);
        formPanel.add(txtEmail);
        formPanel.add(lblPhone);
        formPanel.add(txtPhone);
        formPanel.add(lblMembership);
        formPanel.add(cmbMembership);
        formPanel.add(lblDept);
        formPanel.add(cmbDepartment);
        formPanel.add(lblIdCard);
        formPanel.add(idPanel);

        centerPanel.add(formPanel, BorderLayout.CENTER);

        // --- Right Side Avatar & Register Button Card ---
        JPanel rightCard = new JPanel();
        rightCard.setLayout(new BoxLayout(rightCard, BoxLayout.Y_AXIS));
        rightCard.setBackground(Color.WHITE);
        rightCard.setPreferredSize(new Dimension(170, 0));

        // Avatar Placeholder Box
        JPanel avatarBox = new JPanel();
        avatarBox.setLayout(new BoxLayout(avatarBox, BoxLayout.Y_AXIS));
        avatarBox.setBackground(new Color(235, 245, 255));
        avatarBox.setBorder(BorderFactory.createLineBorder(new Color(190, 210, 235), 2));
        
        JLabel avatarIcon = new JLabel("👤");
        avatarIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
        avatarIcon.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        avatarBox.add(Box.createVerticalGlue());
        avatarBox.add(avatarIcon);
        avatarBox.add(Box.createVerticalGlue());
        avatarBox.setMaximumSize(new Dimension(160, 140));

        // Register Member Button under avatar box
        btnRegister = new JButton("<html><center>REGISTER<br>MEMBER</center></html>");
        btnRegister.setBackground(new Color(35, 100, 220));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFont(new Font("Arial", Font.BOLD, 12));
        btnRegister.setFocusPainted(false);
        btnRegister.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRegister.setMaximumSize(new Dimension(160, 45));

        rightCard.add(Box.createVerticalStrut(20));
        rightCard.add(avatarBox);
        rightCard.add(Box.createVerticalStrut(15));
        rightCard.add(btnRegister);
        rightCard.add(Box.createVerticalGlue());

        centerPanel.add(rightCard, BorderLayout.EAST);
        add(centerPanel, BorderLayout.CENTER);

        // ================= 3. BOTTOM BUTTON PANEL =================
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        JButton btnSubmit = new JButton("✓ Register");
        btnReset = new JButton("Reset");

        btnSubmit.setBackground(new Color(35, 100, 220));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFont(new Font("Arial", Font.BOLD, 13));
        btnSubmit.setFocusPainted(false);

        btnReset.setBackground(new Color(210, 40, 40));
        btnReset.setForeground(Color.WHITE);
        btnReset.setFont(new Font("Arial", Font.BOLD, 13));
        btnReset.setFocusPainted(false);

        buttonPanel.add(btnSubmit);
        buttonPanel.add(buttonPanel.add(btnReset) == null ? btnReset : btnReset); // clean addition

        add(buttonPanel, BorderLayout.SOUTH);

        // ================= 4. BUTTON ACTIONS =================
        btnSubmit.addActionListener(this);
        btnRegister.addActionListener(this);
        btnReset.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnReset) {
            txtName.setText("");
            txtEmail.setText("");
            txtPhone.setText("");
            txtIdCard.setText("");
            cmbMembership.setSelectedIndex(0);
            cmbDepartment.setSelectedIndex(0);
        } else {
            JOptionPane.showMessageDialog(this, "Member registered successfully!");
        }
    }
}