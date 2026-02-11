package com.example.patientmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddPatientPanel extends JPanel {
    private JTextField patientIdField, firstNameField, lastNameField, middleNameField, ageField, genderField, bloodGroupField, bodyWeightField, treatmentField, contactNoField, addressField, bedNoField, entryDateField, exitDateField;


    public AddPatientPanel() {
        setLayout(new BorderLayout());
//
//        // Add your components here
//        // For demonstration purposes, I'll add a simple label
//        add(new JLabel("Add Patient Panel"), BorderLayout.CENTER);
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
        gbc.insets = new Insets(0, 70, 7, 70);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Add a title label
        JLabel titleLabel = new JLabel("Add Patient");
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

        // Add fields for patient details (left column)
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel patientIdLabel = new JLabel("Patient ID:");
        patientIdLabel.setFont(labelFont);
        panel.add(patientIdLabel, gbc);
        patientIdField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(patientIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel firstNameLabel = new JLabel("First Name:");
        firstNameLabel.setFont(labelFont);
        panel.add(firstNameLabel, gbc);
        firstNameField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(firstNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel lastNameLabel = new JLabel("Last Name:");
        lastNameLabel.setFont(labelFont);
        panel.add(lastNameLabel, gbc);
        lastNameField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(lastNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel middleNameLabel = new JLabel("Middle Name:");
        middleNameLabel.setFont(labelFont);
        panel.add(middleNameLabel, gbc);
        middleNameField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(middleNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setFont(labelFont);
        panel.add(ageLabel, gbc);
        ageField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(ageField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setFont(labelFont);
        panel.add(genderLabel, gbc);
        genderField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(genderField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        JLabel bloodGroupLabel = new JLabel("Blood Group:");
        bloodGroupLabel.setFont(labelFont);
        panel.add(bloodGroupLabel, gbc);
        bloodGroupField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(bloodGroupField, gbc);

        // Add fields for patient details (right column)
        gbc.gridx = 0;
        gbc.gridy = 8;
        JLabel bodyWeightLabel = new JLabel("Body Weight:");
        bodyWeightLabel.setFont(labelFont);
        panel.add(bodyWeightLabel, gbc);
        bodyWeightField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(bodyWeightField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 9;
        JLabel treatmentLabel = new JLabel("Treatment:");
        treatmentLabel.setFont(labelFont);
        panel.add(treatmentLabel, gbc);
        treatmentField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(treatmentField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 10;
        JLabel contactNoLabel = new JLabel("Contact No:");
        contactNoLabel.setFont(labelFont);
        panel.add(contactNoLabel, gbc);
        contactNoField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(contactNoField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 11;
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setFont(labelFont);
        panel.add(addressLabel, gbc);
        addressField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(addressField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 12;
        JLabel bedNoLabel = new JLabel("Bed No:");
        bedNoLabel.setFont(labelFont);
        panel.add(bedNoLabel, gbc);
        bedNoField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(bedNoField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 13;
        JLabel entryDateLabel = new JLabel("Entry Date (YYYY-MM-DD):");
        entryDateLabel.setFont(labelFont);
        panel.add(entryDateLabel, gbc);
        entryDateField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(entryDateField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 14;
        JLabel exitDateLabel = new JLabel("Exit Date (YYYY-MM-DD):");
        exitDateLabel.setFont(labelFont);
        panel.add(exitDateLabel, gbc);
        exitDateField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(exitDateField, gbc);

        // Add save button
        JButton saveButton = new JButton("Save");
        saveButton.setBackground(new Color(40, 167, 69));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));
        saveButton.addActionListener(new SaveActionListener());
        gbc.gridx = 0;
        gbc.gridy = 15;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(saveButton, gbc);

        // Add the panel to a scroll pane
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        add(scrollPane);
    }

    private class SaveActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String patientId = patientIdField.getText();
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String middleName = middleNameField.getText();
            String age = ageField.getText();
            String gender = genderField.getText();
            String bloodGroup = bloodGroupField.getText();
            String bodyWeight = bodyWeightField.getText();
            String treatment = treatmentField.getText();
            String contactNo = contactNoField.getText();
            String address = addressField.getText();
            String bedNo = bedNoField.getText();
            String entryDate = entryDateField.getText();
            String exitDate = exitDateField.getText();

            try (Connection connection = DatabaseConnection.getConnection()) {
                String query = "INSERT INTO patients (patient_id, first_name, last_name, middle_name, age, gender, blood_group, body_weight, treatment, contact_no, address, bed_no, entry_date, exit_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, patientId);
                    statement.setString(2, firstName);
                    statement.setString(3, lastName);
                    statement.setString(4, middleName);
                    statement.setString(5, age);
                    statement.setString(6, gender);
                    statement.setString(7, bloodGroup);
                    statement.setString(8, bodyWeight);
                    statement.setString(9, treatment);
                    statement.setString(10, contactNo);
                    statement.setString(11, address);
                    statement.setString(12, bedNo);
                    statement.setString(13, entryDate);
                    statement.setString(14, exitDate);
                    statement.executeUpdate();
                    JOptionPane.showMessageDialog(AddPatientPanel.this, "Patient added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}