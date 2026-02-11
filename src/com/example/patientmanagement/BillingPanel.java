package com.example.patientmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.sql.*;

import static java.awt.print.Printable.NO_SUCH_PAGE;

public class BillingPanel extends JPanel {
    private JTextField patientIdField;
    private JLabel patientDetailsLabel;
    private JTextField treatmentCostField;
    private JTextField roomChargesField;
    private JTextField otherChargesField;
    private JLabel totalAmountLabel;

    // Update with your actual database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/patient_management_system";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";

    public BillingPanel() {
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

        // Main panel for the billing details
        JPanel mainPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        mainPanel.setBackground(Color.WHITE);

        // Add billing fields
        mainPanel.add(new JLabel("Treatment Cost:"));
        treatmentCostField = new JTextField();
        mainPanel.add(treatmentCostField);

        mainPanel.add(new JLabel("Room Charges:"));
        roomChargesField = new JTextField();
        mainPanel.add(roomChargesField);

        mainPanel.add(new JLabel("Other Charges:"));
        otherChargesField = new JTextField();
        mainPanel.add(otherChargesField);

        mainPanel.add(new JLabel("Total Amount:"));
        totalAmountLabel = new JLabel("0.00");
        mainPanel.add(totalAmountLabel);

        JButton calculateButton = new JButton("Calculate Total");
        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateTotalAmount();
            }
        });
        mainPanel.add(calculateButton);

        JButton printButton = new JButton("Print Bill");
        printButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                printBill();
            }
        });
        mainPanel.add(printButton);

        add(mainPanel, BorderLayout.CENTER);
    }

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
                    String firstName = rs.getString("first_name");
                    String lastName = rs.getString("last_name");
                    String middleName = rs.getString("middle_name");
                    int age = rs.getInt("age");
                    String gender = rs.getString("gender");
                    String bloodGroup = rs.getString("blood_group");
                    String contactNo = rs.getString("contact_no");
                    String address = rs.getString("address");

                    String detailsHtml = "<html>Patient Name: " + firstName + " " +
                            (middleName != null && !middleName.isEmpty() ? middleName + " " : "") + lastName +
                            "<br>Age: " + age +
                            "<br>Gender: " + gender +
                            "<br>Blood Group: " + bloodGroup +
                            "<br>Contact: " + contactNo +
                            "<br>Address: " + address + "</html>";
                    patientDetailsLabel.setText(detailsHtml);
                } else {
                    patientDetailsLabel.setText("Patient not found.");
                    JOptionPane.showMessageDialog(this, "No patient data found for ID: " + patientId, "Not Found", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching patient details: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void calculateTotalAmount() {
        try {
            double treatmentCost = Double.parseDouble(treatmentCostField.getText().trim());
            double roomCharges = Double.parseDouble(roomChargesField.getText().trim());
            double otherCharges = Double.parseDouble(otherChargesField.getText().trim());

            double totalAmount = treatmentCost + roomCharges + otherCharges;
            totalAmountLabel.setText(String.format("%.2f", totalAmount));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for all charges", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void printBill() {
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

                // Print billing details
                g2d.setFont(new Font("Arial", Font.BOLD, 16));
                g2d.drawString("Billing Details:", 100, yPos);
                yPos += 20;
                g2d.setFont(new Font("Arial", Font.PLAIN, 14));
                g2d.drawString("Treatment Cost: " + treatmentCostField.getText().trim(), 100, yPos);
                yPos += 18;
                g2d.drawString("Room Charges: " + roomChargesField.getText().trim(), 100, yPos);
                yPos += 18;
                g2d.drawString("Other Charges: " + otherChargesField.getText().trim(), 100, yPos);
                yPos += 18;
                g2d.drawString("Total Amount: " + totalAmountLabel.getText(), 100, yPos);

                return PAGE_EXISTS;
            }
        });

        boolean doPrint = job.printDialog();
        if (doPrint) {
            try {
                job.print();
                JOptionPane.showMessageDialog(BillingPanel.this, "Bill printed successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (PrinterException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(BillingPanel.this, "Failed to print the bill", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(BillingPanel.this, "Printing canceled", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}