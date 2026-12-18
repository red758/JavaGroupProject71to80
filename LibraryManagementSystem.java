import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LibraryManagementSystem extends JFrame implements ActionListener {
    JTextField t1;
    JPasswordField t2;
    JButton b1, b2;

    public LibraryManagementSystem() {
        setTitle("Login Form");
        setSize(650, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main container with white background
        Container c = getContentPane();
        c.setLayout(new BorderLayout());
        c.setBackground(Color.WHITE);

        // ================= TOP TITLE BAR =================
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.setBackground(new Color(230, 240, 255));
        JLabel winTitle = new JLabel("  Login Form");
        winTitle.setFont(new Font("Arial", Font.BOLD, 12));
        winTitle.setForeground(new Color(70, 90, 120));
        topBar.add(winTitle);
        c.add(topBar, BorderLayout.NORTH);

        // ================= CENTER SPLIT PANEL =================
        // We split the form into Left (Blue Banner) and Right (Input Form)
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 0, 0));

        // --- LEFT PANEL: Blue Brand Card ---
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(235, 245, 255));
        leftPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 220, 245), 1));

        JLabel iconLabel = new JLabel("📖 🔍"); // Simple text/emoji representation of the book & search icon
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 45));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel brandTitle = new JLabel("Library Management");
        brandTitle.setFont(new Font("Arial", Font.BOLD, 15));
        brandTitle.setForeground(new Color(30, 90, 180));
        brandTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel brandSub = new JLabel("System");
        brandSub.setFont(new Font("Arial", Font.BOLD, 15));
        brandSub.setForeground(new Color(30, 90, 180));
        brandSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel brandTagline = new JLabel("Read • Learn • Grow");
        brandTagline.setFont(new Font("Arial", Font.ITALIC, 11));
        brandTagline.setForeground(new Color(90, 120, 160));
        brandTagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(iconLabel);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(brandTitle);
        leftPanel.add(brandSub);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(brandTagline);
        leftPanel.add(Box.createVerticalGlue());

        centerPanel.add(leftPanel);

        // --- RIGHT PANEL: Input Fields & Buttons ---
        JPanel rightPanel = new JPanel(null); // Absolute layout inside right card for precise positioning
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));

        // Username icon/label + Field
        JLabel userIcon = new JLabel("👤");
        userIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
        userIcon.setBounds(30, 75, 25, 25);
        rightPanel.add(userIcon);

        t1 = new JTextField("librarian"); // Matches mockup placeholder
        t1.setBounds(60, 75, 210, 30);
        t1.setFont(new Font("Arial", Font.PLAIN, 13));
        rightPanel.add(t1);

        // Password icon/label + Field
        JLabel passIcon = new JLabel("🔒");
        passIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
        passIcon.setBounds(30, 125, 25, 25);
        rightPanel.add(passIcon);

        t2 = new JPasswordField("password"); // Matches mockup placeholder
        t2.setBounds(60, 125, 210, 30);
        t2.setFont(new Font("Arial", Font.PLAIN, 13));
        rightPanel.add(t2);

        // Login Button (Wide Blue Button)
        b1 = new JButton("→ Login");
        b1.setBounds(60, 175, 210, 35);
        b1.setBackground(new Color(35, 100, 220));
        b1.setForeground(Color.WHITE);
        b1.setFont(new Font("Arial", Font.BOLD, 13));
        b1.setFocusPainted(false);
        rightPanel.add(b1);

        // Clear Button (Light Gray Button)
        b2 = new JButton("↻ Clear");
        b2.setBounds(60, 220, 210, 30);
        b2.setBackground(new Color(230, 235, 240));
        b2.setForeground(Color.DARK_GRAY);
        b2.setFont(new Font("Arial", Font.BOLD, 12));
        b2.setFocusPainted(false);
        rightPanel.add(b2);

        centerPanel.add(rightPanel);
        c.add(centerPanel, BorderLayout.CENTER);

        // Listeners
        b1.addActionListener(this);
        b2.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == b1) {
            String username = t1.getText();
            String password = new String(t2.getPassword());

            if((username.equals("librarian") || username.equals("admin")) && !password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose(); // Close login window
                new MainApp(); // Open Main Dashboard
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        if(ae.getSource() == b2) {
            t1.setText("");
            t2.setText("");
        }
    }

    public static void main(String[] args) {
        new LibraryManagementSystem();
    }
}