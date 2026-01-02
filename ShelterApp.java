package com.example.coexist.Shelter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ShelterApp {

    private Shelter shelter;
    private JTextArea displayArea;

    public ShelterApp() {
        shelter = new Shelter("Co-exist", "Kollam");
        createUI();
    }

    private void createUI() {
        JFrame frame = new JFrame("🏠 com.example.coexist.Shelter & Volunteer Manager - " + shelter.getName());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(650, 450);

        // ===== Display Area =====
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        displayArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(displayArea);

        // ===== Add Volunteer Section =====
        JTextField nameField = new JTextField(12);
        JTextField ageField = new JTextField(5);
        JTextField roleField = new JTextField(10);

        JButton addButton = new JButton("➕ Add Volunteer");
        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String role = roleField.getText();

                if (!name.isEmpty() && !role.isEmpty()) {
                    Volunteer v = new Volunteer(name, age, role);
                    shelter.addVolunteer(v);
                    updateDisplay();
                    nameField.setText(""); ageField.setText(""); roleField.setText("");
                } else {
                    JOptionPane.showMessageDialog(frame, "⚠ Please fill all fields!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "⚠ Age must be a number!");
            }
        });

// Using GridBagLayout for aligned labels and fields
        JPanel addPanel = new JPanel(new GridBagLayout());
        addPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        addPanel.setBackground(new Color(232, 245, 233)); // light green

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        addPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        addPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        addPanel.add(new JLabel("Age:"), gbc);
        gbc.gridx = 1;
        addPanel.add(ageField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        addPanel.add(new JLabel("Role:"), gbc);
        gbc.gridx = 1;
        addPanel.add(roleField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        addPanel.add(addButton, gbc);


        // ===== Remove Volunteer Section =====
        JTextField removeField = new JTextField(12);
        JButton removeButton = new JButton("🗑 Remove Volunteer");
        removeButton.addActionListener(e -> {
            String name = removeField.getText();
            boolean removed = shelter.removeVolunteer(name);
            if (!removed) {
                JOptionPane.showMessageDialog(frame, "ℹ No volunteer found with that name.");
            }
            updateDisplay();
            removeField.setText("");
        });

        JPanel removePanel = new JPanel(new GridLayout(0, 1, 5, 5));
        removePanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        removePanel.setBackground(new Color(255, 235, 238)); // light red
        removePanel.add(new JLabel("Remove Volunteer:"));
        removePanel.add(removeField);
        removePanel.add(removeButton);

        // ===== List Volunteers Button =====
        JButton listButton = new JButton("📋 List Volunteers");
        listButton.addActionListener(e -> updateDisplay());

        // ===== Actions Layout =====
        JPanel actions = new JPanel();
        actions.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        actions.add(addPanel);
        actions.add(removePanel);
        actions.add(listButton);

        // ===== Root Layout =====
        JPanel root = new JPanel();
        root.setLayout(new BorderLayout(15, 15));
        root.setBorder(new EmptyBorder(15, 15, 15, 15));
        root.setBackground(Color.WHITE);
        root.add(scrollPane, BorderLayout.CENTER);
        root.add(actions, BorderLayout.SOUTH);

        frame.setContentPane(root);
        frame.setVisible(true);
    }

    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("Volunteers in ").append(shelter.getName())
                .append(" (").append(shelter.getLocation()).append("):\n\n");

        if (shelter.getVolunteers().isEmpty()) {
            sb.append("No volunteers available.\n");
        } else {
            for (Volunteer v : shelter.getVolunteers()) {
                sb.append(v).append("\n");
            }
        }
        displayArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ShelterApp::new);
    }
}
