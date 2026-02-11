package com.example.patientmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UpdatePatientPanel extends JPanel {
    private JTextField patientIdField;
    private JTextField[] patientFields;
    private JButton searchButton, updateButton;

    public UpdatePatientPanel() {
        setLayout(new BorderLayout());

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

        // Create a panel for the form
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Add a title label
        JLabel titleLabel = new JLabel("Update Patient");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24)); // Make the heading bigger
        titleLabel.setForeground(new Color(0, 123, 255));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.NORTH; // Position the label at the top
        panel.add(titleLabel, gbc);

        // Set label font
        Font labelFont = new Font("Arial", Font.BOLD, 16);

        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST; // Align labels to the left

        // Add search field for patient ID
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel patientIdLabel = new JLabel("Patient ID:");
        patientIdLabel.setFont(labelFont);
        panel.add(patientIdLabel, gbc);
        patientIdField = new JTextField(20);
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 10, 10, 40); // Add horizontal space
        panel.add(patientIdField, gbc);

        // Add search button
        searchButton = new JButton("Search");
        searchButton.setBackground(new Color(0, 123, 255));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFont(new Font("Arial", Font.BOLD, 14));
        searchButton.addActionListener(new SearchActionListener());
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 10, 10, 10); // Reset insets
        panel.add(searchButton, gbc);

        // Add fields for patient details (left column)
        String[] labels = {"First Name", "Last Name", "Middle Name", "Age", "Gender", "Blood Group", "Body Weight", "Treatment", "Contact No", "Address", "Bed No", "Entry Date", "Exit Date"};
        patientFields = new JTextField[labels.length];
        int gridy = 3;
        for (int i = 0; i < labels.length; i++) {
            gbc.gridy = gridy++;
            gbc.gridx = 0;
            JLabel label = new JLabel(labels[i] + ":");
            label.setFont(labelFont);
            panel.add(label, gbc);
            patientFields[i] = new JTextField(20);
            gbc.gridx = 1;
            gbc.insets = new Insets(10, 10, 10, 40); // Add horizontal space
            panel.add(patientFields[i], gbc);
        }

        // Add update button
        updateButton = new JButton("Update");
        updateButton.setBackground(new Color(255, 193, 7));
        updateButton.setForeground(Color.WHITE);
        updateButton.setFont(new Font("Arial", Font.BOLD, 14));
        updateButton.addActionListener(new UpdateActionListener());
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 10, 10, 10); // Reset insets
        panel.add(updateButton, gbc);

        // Add the panel to a scroll pane
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        add(scrollPane);
    }

    private class SearchActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String patientId = patientIdField.getText();
            try (Connection connection = DatabaseConnection.getConnection()) {
                String query = "SELECT * FROM patients WHERE patient_id = ?";
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, patientId);
                    try (ResultSet resultSet = statement.executeQuery()) {
                        if (resultSet.next()) {
                            for (int i = 0; i < patientFields.length; i++) {
                                patientFields[i].setText(resultSet.getString(i + 2));
                            }
                        } else {
                            JOptionPane.showMessageDialog(UpdatePatientPanel.this, "Patient not found", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    private class UpdateActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String patientId = patientIdField.getText();
            String firstName = patientFields[0].getText();
            String lastName = patientFields[1].getText();
            String middleName = patientFields[2].getText();
            String age = patientFields[3].getText();
            String gender = patientFields[4].getText();
            String bloodGroup = patientFields[5].getText();
            String bodyWeight = patientFields[6].getText();
            String treatment = patientFields[7].getText();
            String contactNo = patientFields[8].getText();
            String address = patientFields[9].getText();
            String bedNo = patientFields[10].getText();
            String entryDate = patientFields[11].getText();
            String exitDate = patientFields[12].getText();

            try (Connection connection = DatabaseConnection.getConnection()) {
                String query = "UPDATE patients SET first_name = ?, last_name = ?, middle_name = ?, age = ?, gender = ?, blood_group = ?, body_weight = ?, treatment = ?, contact_no = ?, address = ?, bed_no = ?, entry_date = ?, exit_date = ? WHERE patient_id = ?";
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, firstName);
                    statement.setString(2, lastName);
                    statement.setString(3, middleName);
                    statement.setString(4, age);
                    statement.setString(5, gender);
                    statement.setString(6, bloodGroup);
                    statement.setString(7, bodyWeight);
                    statement.setString(8, treatment);
                    statement.setString(9, contactNo);
                    statement.setString(10, address);
                    statement.setString(11, bedNo);
                    statement.setString(12, entryDate);
                    statement.setString(13, exitDate);
                    statement.setString(14, patientId);
                    statement.executeUpdate();
                    JOptionPane.showMessageDialog(UpdatePatientPanel.this, "Patient updated successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}