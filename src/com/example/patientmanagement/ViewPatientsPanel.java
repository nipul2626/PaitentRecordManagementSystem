package com.example.patientmanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ViewPatientsPanel extends JPanel {
    private JTable patientsTable;

    public ViewPatientsPanel() {
        setLayout(new BorderLayout());

        // Create a panel for the table
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        // Add a title label
        JLabel titleLabel = new JLabel("View Patients");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24)); // Make the heading bigger
        titleLabel.setForeground(new Color(0, 123, 255));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(titleLabel, BorderLayout.NORTH);

        // Create a table for displaying patients
        patientsTable = new JTable();
        loadPatientsData();

        // Add the table to a scroll pane
        JScrollPane scrollPane = new JScrollPane(patientsTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Add the panel to the frame
        add(panel, BorderLayout.CENTER);
    }

    private void loadPatientsData() {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String query = "SELECT * FROM patients";
            try (PreparedStatement statement = connection.prepareStatement(query);
                 ResultSet resultSet = statement.executeQuery()) {

                // Get ResultSet metadata
                int columnCount = resultSet.getMetaData().getColumnCount();
                Object[] columnNames = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    columnNames[i - 1] = resultSet.getMetaData().getColumnName(i);
                }

                // Get rows data
                List<Object[]> rowDataList = new ArrayList<>();
                while (resultSet.next()) {
                    Object[] rowData = new Object[columnCount];
                    for (int colIndex = 1; colIndex <= columnCount; colIndex++) {
                        rowData[colIndex - 1] = resultSet.getObject(colIndex);
                    }
                    rowDataList.add(rowData);
                }

                // Convert List to array
                Object[][] rowData = rowDataList.toArray(new Object[0][]);

                // Set the table model
                patientsTable.setModel(new javax.swing.table.DefaultTableModel(rowData, columnNames));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}