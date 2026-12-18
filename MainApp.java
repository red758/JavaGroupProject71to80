import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainApp extends JFrame implements ActionListener {
    
    JPanel cardPanel;
    CardLayout cardLayout;
    
    JButton btnDashboard, btnCatalog, btnMember, btnIssueReturn, btnFine, btnLogout, btnRenewal  ;

    public MainApp() {
        setTitle("Library Management System - Dashboard");
        setSize(1050, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. TOP HEADER TITLE BAR
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(30, 65, 175));
        JLabel title = new JLabel("  Library Management System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // 2. SIDEBAR NAVIGATION PANEL
        JPanel sidebar = new JPanel(new GridLayout(7, 1, 5, 5));
        sidebar.setBackground(new Color(240, 240, 240));
        sidebar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnDashboard = new JButton("Dashboard");
        btnCatalog = new JButton("Book Catalog");
        btnMember = new JButton("Member Registration");
        btnIssueReturn = new JButton("Issue / Return");
        btnFine = new JButton("Overdue Fines");
        btnRenewal = new JButton("Due Date & Renewal");
        btnLogout = new JButton("Logout");
        btnLogout.setForeground(Color.RED);

        // Add Listeners
        btnDashboard.addActionListener(this);
        btnCatalog.addActionListener(this);
        btnMember.addActionListener(this);
        btnIssueReturn.addActionListener(this);
        btnFine.addActionListener(this);
	btnRenewal.addActionListener(this);
        btnLogout.addActionListener(this);

        sidebar.add(btnDashboard);
        sidebar.add(btnCatalog);
        sidebar.add(btnMember);
        sidebar.add(btnIssueReturn);
        sidebar.add(btnFine);
        sidebar.add(btnRenewal);
        sidebar.add(btnLogout);

        add(sidebar, BorderLayout.WEST);

        // 3. CENTER CONTENT CONTAINER (CardLayout to switch pages)
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Instantiate all your module panels
        JPanel dashboardPanel = LibraryDashboard.createDashboardPanel();
        JPanel catalogPanel = new BookCatalogForm(); // (Assumes your book form code is in a class named BookCatalogForm returning a JPanel)
        JPanel memberPanel = new MemberRegistration();
        JPanel issuePanel = new BookIssueAndReturn();
        JPanel finePanel = FineSummary.createFineSummaryPanel();
	JPanel renewalPanel = new DueDateAndRenewal();

        // Add them to the card container with tag names
        cardPanel.add(dashboardPanel, "DASHBOARD");
        cardPanel.add(catalogPanel, "CATALOG");
        cardPanel.add(memberPanel, "MEMBER");
        cardPanel.add(issuePanel, "ISSUE");
        cardPanel.add(finePanel, "FINE");
	cardPanel.add(renewalPanel, "RENEWAL");

        add(cardPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Handle Sidebar Button Clicks to Switch Views
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnDashboard) {
            cardLayout.show(cardPanel, "DASHBOARD");
        } else if (e.getSource() == btnCatalog) {
            cardLayout.show(cardPanel, "CATALOG");
        } else if (e.getSource() == btnMember) {
            cardLayout.show(cardPanel, "MEMBER");
        } else if (e.getSource() == btnIssueReturn) {
            cardLayout.show(cardPanel, "ISSUE");
        } else if (e.getSource() == btnFine) {
            cardLayout.show(cardPanel, "FINE");
        } else if (e.getSource() == btnRenewal) {
    	    cardLayout.show(cardPanel, "RENEWAL");
	} else if (e.getSource() == btnLogout) {
            dispose(); // Close dashboard
            new LibraryManagementSystem(); // Re-open login screen
        }
    }
}