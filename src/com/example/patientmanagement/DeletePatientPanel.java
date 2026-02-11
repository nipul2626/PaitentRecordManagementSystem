package com.example.patientmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DeletePatientPanel extends JPanel {
    private JTextField patientIdField;
    private JTextField[] patientFields;
    private JButton searchButton, deleteButton;

    public DeletePatientPanel() {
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
        JLabel titleLabel = new JLabel("Delete Patient");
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
            patientFields[i].setEditable(false);
            gbc.gridx = 1;
            panel.add(patientFields[i], gbc);
        }

        // Add delete button
        deleteButton = new JButton("Delete");
        deleteButton.setBackground(new Color(220, 53, 69));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFont(new Font("Arial", Font.BOLD, 14));
        deleteButton.addActionListener(new DeleteActionListener());
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(deleteButton, gbc);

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
                            JOptionPane.showMessageDialog(DeletePatientPanel.this, "Patient not found", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    private class DeleteActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String patientId = patientIdField.getText();
            try (Connection connection = DatabaseConnection.getConnection()) {
                String query = "DELETE FROM patients WHERE patient_id = ?";
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, patientId);
                    int rowsAffected = statement.executeUpdate();
                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(DeletePatientPanel.this, "Patient deleted successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                        for (JTextField field : patientFields) {
                            field.setText("");
                        }
                        patientIdField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(DeletePatientPanel.this, "Patient not found", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}