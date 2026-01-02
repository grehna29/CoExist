package com.example.coexist.Shelter;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class VolunteerManagementView {

    private Shelter shelter;
    private TextArea displayArea;

    public VolunteerManagementView() {
        shelter = new Shelter("Co-exist", "Kollam");
    }

    public Parent getView() {
        displayArea = new TextArea();
        displayArea.setEditable(false);
        displayArea.setPrefHeight(200);

        // Input fields for adding volunteers
        TextField nameField = new TextField();
        nameField.setPromptText("Name");

        TextField ageField = new TextField();
        ageField.setPromptText("Age");

        TextField roleField = new TextField();
        roleField.setPromptText("Role");

        Button addButton = new Button("➕ Add Volunteer");
        addButton.setOnAction(e -> {
            try {
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String role = roleField.getText();

                if (name.isEmpty() || role.isEmpty()) {
                    showAlert("Warning", "Please fill all fields!");
                    return;
                }

                Volunteer v = new Volunteer(name, age, role);
                shelter.addVolunteer(v);
                updateDisplay();
                nameField.clear();
                ageField.clear();
                roleField.clear();

            } catch (NumberFormatException ex) {
                showAlert("Error", "Age must be a number!");
            }
        });

        // Remove volunteer section
        TextField removeField = new TextField();
        removeField.setPromptText("Name to Remove");

        Button removeButton = new Button("🗑 Remove Volunteer");
        removeButton.setOnAction(e -> {
            String name = removeField.getText();
            boolean removed = shelter.removeVolunteer(name);
            if (!removed) {
                showAlert("Info", "No volunteer found with that name.");
            }
            updateDisplay();
            removeField.clear();
        });

        // List volunteers button
        Button listButton = new Button("📋 List Volunteers");
        listButton.setOnAction(e -> updateDisplay());

        // Layouts
        VBox addSection = new VBox(10,
                new Label("Add a Volunteer:"), nameField, ageField, roleField, addButton);
        addSection.setPadding(new Insets(10));
        addSection.setStyle("-fx-background-color: #e8f5e9; -fx-border-radius: 10;");

        VBox removeSection = new VBox(10,
                new Label("Remove a Volunteer:"), removeField, removeButton);
        removeSection.setPadding(new Insets(10));
        removeSection.setStyle("-fx-background-color: #ffebee; -fx-border-radius: 10;");

        HBox actions = new HBox(20, addSection, removeSection, listButton);
        actions.setPadding(new Insets(10));

        VBox root = new VBox(15, displayArea, actions);
        root.setPadding(new Insets(15));
        root.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 14;");

        updateDisplay();
        return root;
    }

    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("Volunteers in ").append(shelter.getName())
                .append(" (").append(shelter.getLocation()).append("):\n\n");

        if (shelter.getVolunteers().isEmpty()) {
            sb.append("No volunteers available.\n");
        } else {
            for (Volunteer v : shelter.getVolunteers()) {
                sb.append("👤 ").append(v.getName())
                        .append(" — Age: ").append(v.getAge())
                        .append(" — Role: ").append(v.getRole())
                        .append("\n");
            }
        }

        displayArea.setText(sb.toString());
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }
}
