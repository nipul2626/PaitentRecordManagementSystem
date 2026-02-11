package com.example.patientmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashboardFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel cardPanel;

    public DashboardFrame() {
        setTitle("Patient Management System Dashboard");
        setSize(1024, 768); // Increased window size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Set a modern look and feel
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            // Nimbus is not available, fall back to the system look and feel
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        // Create a main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // Create a header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 123, 255));
        headerPanel.setPreferredSize(new Dimension(800, 100));
        JLabel headerLabel = new JLabel("Patient Management System");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 36));
        headerPanel.add(headerLabel);

        // Create a footer panel
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(0, 123, 255));
        footerPanel.setPreferredSize(new Dimension(800, 50));
        JLabel footerLabel = new JLabel("© 2025 Patient Management System");
        footerLabel.setForeground(Color.WHITE);
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        footerPanel.add(footerLabel);

        // Create a panel for the buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(0, 1, 20, 20));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // Add buttons to the panel
        JButton addButton = createButton("Add Patient");
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "AddPatientPanel");
            }
        });
        buttonPanel.add(addButton);

        JButton viewButton = createButton("View Patients");
        viewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "ViewPatientsPanel");
            }
        });
        buttonPanel.add(viewButton);

        JButton updateButton = createButton("Update Patient");
        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "UpdatePatientPanel");
            }
        });
        buttonPanel.add(updateButton);

        JButton deleteButton = createButton("Delete Patient");
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "DeletePatientPanel");
            }
        });
        buttonPanel.add(deleteButton);

        JButton bookAppointmentButton = createButton("Book Appointment");
        bookAppointmentButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "BookAppointmentPanel");
            }
        });
        buttonPanel.add(bookAppointmentButton);

        JButton prescriptionButton = createButton("Prescription");
        prescriptionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "PrescriptionPanel");
            }
        });
        buttonPanel.add(prescriptionButton);

        JButton patientReportButton = createButton("Patient Report");
        patientReportButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "PatientReportPanel");
            }
        });
        buttonPanel.add(patientReportButton);

        // New button for "Billing"
        JButton billingButton = createButton("Billing");
        billingButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "BillingPanel");
            }
        });
        buttonPanel.add(billingButton);

        // Create card panel with CardLayout
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.add(new AddPatientPanel(), "AddPatientPanel");
        cardPanel.add(new ViewPatientsPanel(), "ViewPatientsPanel");
        cardPanel.add(new UpdatePatientPanel(), "UpdatePatientPanel");
        cardPanel.add(new DeletePatientPanel(), "DeletePatientPanel");
        cardPanel.add(new BookAppointmentPanel(), "BookAppointmentPanel");
        cardPanel.add(new PrescriptionPanel(), "PrescriptionPanel");
        cardPanel.add(new PatientReportPanel(), "PatientReportPanel");
        cardPanel.add(new BillingPanel(), "BillingPanel");

        // Add header, button panel, card panel, and footer to the main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.WEST);
        mainPanel.add(cardPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        // Add the main panel to the frame
        add(mainPanel);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(40, 167, 69));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new DashboardFrame().setVisible(true);
            }
        });
    }
}