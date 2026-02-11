package com.example.patientmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookAppointmentPanel extends JPanel {
    private JTextField patientIdField, appointmentDateField, appointmentTimeField, reasonField;
    private JComboBox<String> doctorComboBox;

    public BookAppointmentPanel() {
        setLayout(new BorderLayout());

        // Create a panel for the form
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Add a title label
        JLabel titleLabel = new JLabel("Book Appointment");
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

        // Add fields for appointment details
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel patientIdLabel = new JLabel("Patient ID:");
        patientIdLabel.setFont(labelFont);
        panel.add(patientIdLabel, gbc);
        patientIdField = new JTextField(20);
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 10, 10, 40); // Add horizontal space
        panel.add(patientIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel appointmentDateLabel = new JLabel("Appointment Date (YYYY-MM-DD):");
        appointmentDateLabel.setFont(labelFont);
        panel.add(appointmentDateLabel, gbc);
        appointmentDateField = new JTextField(20);
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 10, 10, 40); // Add horizontal space
        panel.add(appointmentDateField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel appointmentTimeLabel = new JLabel("Appointment Time (HH:MM):");
        appointmentTimeLabel.setFont(labelFont);
        panel.add(appointmentTimeLabel, gbc);
        appointmentTimeField = new JTextField(20);
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 10, 10, 40); // Add horizontal space
        panel.add(appointmentTimeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel doctorNameLabel = new JLabel("Doctor Name:");
        doctorNameLabel.setFont(labelFont);
        panel.add(doctorNameLabel, gbc);
        doctorComboBox = new JComboBox<>();
        loadDoctors();
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 10, 10, 40); // Add horizontal space
        panel.add(doctorComboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        JLabel reasonLabel = new JLabel("Reason:");
        reasonLabel.setFont(labelFont);
        panel.add(reasonLabel, gbc);
        reasonField = new JTextField(20);
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 10, 10, 40); // Add horizontal space
        panel.add(reasonField, gbc);

        // Add book button
        JButton bookButton = new JButton("Book");
        bookButton.setBackground(new Color(40, 167, 69));
        bookButton.setForeground(Color.WHITE);
        bookButton.setFont(new Font("Arial", Font.BOLD, 14));
        bookButton.addActionListener(new BookActionListener());
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 10, 10, 10); // Reset insets
        panel.add(bookButton, gbc);

        // Add the panel to a scroll pane
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadDoctors() {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String query = "SELECT doctor_name, designation FROM doctors";
            try (PreparedStatement statement = connection.prepareStatement(query);
                 ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    String doctorName = resultSet.getString("doctor_name");
                    String designation = resultSet.getString("designation");
                    doctorComboBox.addItem(doctorName + " - " + designation);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private boolean isDoctorAvailable(String doctorName, String appointmentDate, String appointmentTime) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String query = "SELECT COUNT(*) FROM appointments WHERE doctor_name = ? AND appointment_date = ? AND appointment_time = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, doctorName);
                statement.setString(2, appointmentDate);
                statement.setString(3, appointmentTime);
                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return resultSet.getInt(1) == 0;
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    private boolean doesPatientExist(String patientId) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String query = "SELECT COUNT(*) FROM patients WHERE patient_id = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, patientId);
                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return resultSet.getInt(1) > 0;
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    private class BookActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String patientId = patientIdField.getText();
            String appointmentDate = appointmentDateField.getText();
            String appointmentTime = appointmentTimeField.getText();
            String doctorName = (String) doctorComboBox.getSelectedItem();
            String reason = reasonField.getText();

            if (!doesPatientExist(patientId)) {
                JOptionPane.showMessageDialog(BookAppointmentPanel.this, "The patient ID does not exist. Please enter a valid patient ID.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (isDoctorAvailable(doctorName, appointmentDate, appointmentTime)) {
                try (Connection connection = DatabaseConnection.getConnection()) {
                    String query = "INSERT INTO appointments (patient_id, appointment_date, appointment_time, doctor_name, reason) VALUES (?, ?, ?, ?, ?)";
                    try (PreparedStatement statement = connection.prepareStatement(query)) {
                        statement.setString(1, patientId);
                        statement.setString(2, appointmentDate);
                        statement.setString(3, appointmentTime);
                        statement.setString(4, doctorName);
                        statement.setString(5, reason);
                        statement.executeUpdate();
                        JOptionPane.showMessageDialog(BookAppointmentPanel.this, "Appointment booked successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(BookAppointmentPanel.this, "The selected doctor is not available at the chosen time. Please choose a different time or doctor.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}