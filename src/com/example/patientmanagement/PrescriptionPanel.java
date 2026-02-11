package com.example.patientmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.awt.print.Printable;
import java.awt.print.PageFormat;
import java.sql.*;

public class PrescriptionPanel extends JPanel {
    private JTextArea prescriptionTextArea;
    private JTextField patientIdField;
    private JLabel patientDetailsLabel;

    // Update with your actual database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/patient_management_system";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";

    public PrescriptionPanel() {
        setLayout(new BorderLayout());

        // Top panel for patient ID entry and displaying patient details
        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel idPanel = new JPanel();
        idPanel.setBackground(Color.WHITE);
        JLabel patientIdLabel = new JLabel("Patient ID:");
        patientIdField = new JTextField(10);
        JButton fetchButton = new JButton("Fetch Patient Details");
        fetchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fetchPatientDetails();
            }
        });
        idPanel.add(patientIdLabel);
        idPanel.add(patientIdField);
        idPanel.add(fetchButton);
        topPanel.add(idPanel, BorderLayout.NORTH);

        patientDetailsLabel = new JLabel("Patient details will be displayed here.");
        patientDetailsLabel.setHorizontalAlignment(JLabel.CENTER);
        patientDetailsLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        topPanel.add(patientDetailsLabel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        // Main panel for the prescription content
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // Set the look and feel
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch(Exception ex) {
                ex.printStackTrace();
            }
        }

        // Title label for the prescription area
        JLabel titleLabel = new JLabel("Prescription");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 123, 255));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Text area for writing the prescription. Users can modify this after patient details are fetched.
        prescriptionTextArea = new JTextArea();
        prescriptionTextArea.setFont(new Font("Arial", Font.PLAIN, 14));
        prescriptionTextArea.setLineWrap(true);
        prescriptionTextArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(prescriptionTextArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Button panel for printing the prescription
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        JButton printButton = new JButton("Print");
        printButton.setBackground(new Color(40, 167, 69));
        printButton.setForeground(Color.WHITE);
        printButton.setFont(new Font("Arial", Font.BOLD, 14));
        printButton.addActionListener(new PrintActionListener());
        buttonPanel.add(printButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
    }

    /**
     * Fetches patient details from the database using the provided patient ID.
     * Updates the patient details label and prescription text area accordingly.
     */
    private void fetchPatientDetails() {
        String patientId = patientIdField.getText().trim();
        if (patientId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a patient ID", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String query = "SELECT * FROM patients WHERE patient_id = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, patientId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // Fetch patient information from the result set
                    String firstName = rs.getString("first_name");
                    String lastName = rs.getString("last_name");
                    String middleName = rs.getString("middle_name");
                    int age = rs.getInt("age");
                    String gender = rs.getString("gender");
                    String bloodGroup = rs.getString("blood_group");
                    String contactNo = rs.getString("contact_no");
                    String address = rs.getString("address");
                    String treatment = rs.getString("treatment");

                    // Format the patient details as HTML for display purposes
                    String detailsHtml = "<html>Patient Name: " + firstName + " " +
                            (middleName != null && !middleName.isEmpty() ? middleName + " " : "") + lastName +
                            "<br>Age: " + age +
                            "<br>Gender: " + gender +
                            "<br>Blood Group: " + bloodGroup +
                            "<br>Contact: " + contactNo +
                            "<br>Address: " + address + "</html>";
                    patientDetailsLabel.setText(detailsHtml);

                    // If a treatment exists, load it into the prescription text area.
                    // Otherwise, load a default prescription template.
                    if (treatment != null && !treatment.isEmpty()) {
                        prescriptionTextArea.setText(treatment);
                    } else {
                        prescriptionTextArea.setText("--------------------------------------------------\n"
                                + "Prescription:\n"
                                + "1. New Medicine - dosage as prescribed\n"
                                + "--------------------------------------------------\n"
                                + "Doctor: [Your Name]\n"
                                + "Date: [Today's Date]\n");
                    }
                } else {
                    patientDetailsLabel.setText("Patient not found.");
                    prescriptionTextArea.setText("");
                    JOptionPane.showMessageDialog(this, "No patient data found for ID: " + patientId, "Not Found", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching patient details: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private class PrintActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            PrinterJob job = PrinterJob.getPrinterJob();
            job.setPrintable(new Printable() {
                public int print(Graphics g, PageFormat pf, int page) throws PrinterException {
                    if (page > 0) {
                        return NO_SUCH_PAGE;
                    }
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.translate(pf.getImageableX(), pf.getImageableY());

                    int yPos = 50; // starting y position

                    // Print hospital header
                    g2d.setFont(new Font("Arial", Font.BOLD, 18));
                    g2d.drawString("XYZ Hospital", 100, yPos);
                    yPos += 25;
                    g2d.setFont(new Font("Arial", Font.PLAIN, 14));
                    g2d.drawString("123 Main Street, City, Country", 100, yPos);
                    yPos += 20;
                    g2d.drawString("Phone: (123) 456-7890", 100, yPos);
                    yPos += 30;

                    // Print patient details
                    String patientDetails = patientDetailsLabel.getText();
                    // Convert simple HTML to plain text (remove simple <html> tags and <br>)
                    if (patientDetails != null && patientDetails.toLowerCase().startsWith("<html>")) {
                        patientDetails = patientDetails.replaceAll("(?i)<br>", "\n");
                        patientDetails = patientDetails.replaceAll("(?i)<[^>]+>", "");
                    }
                    g2d.setFont(new Font("Arial", Font.BOLD, 16));
                    g2d.drawString("Patient Details:", 100, yPos);
                    yPos += 20;
                    g2d.setFont(new Font("Arial", Font.PLAIN, 14));
                    for (String line : patientDetails.split("\n")) {
                        g2d.drawString(line, 100, yPos);
                        yPos += 18;
                    }
                    yPos += 10;

                    // Print prescription details
                    g2d.setFont(new Font("Arial", Font.BOLD, 16));
                    g2d.drawString("Prescription:", 100, yPos);
                    yPos += 20;
                    g2d.setFont(new Font("Arial", Font.PLAIN, 14));

                    // Draw the text from the prescription text area
                    String[] prescriptionLines = prescriptionTextArea.getText().split("\n");
                    for (String line : prescriptionLines) {
                        g2d.drawString(line, 100, yPos);
                        yPos += 18;
                    }

                    return PAGE_EXISTS;
                }
            });

            boolean doPrint = job.printDialog();
            if (doPrint) {
                try {
                    job.print();
                    JOptionPane.showMessageDialog(PrescriptionPanel.this, "Prescription printed successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (PrinterException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(PrescriptionPanel.this, "Failed to print the prescription", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(PrescriptionPanel.this, "Printing canceled", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}