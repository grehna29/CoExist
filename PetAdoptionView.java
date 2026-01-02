package com.example.coexist.Shelter;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

public class PetAdoptionView {

    private Shelter shelter;
    private TextArea displayArea;

    public PetAdoptionView() {
        shelter = new Shelter("CoExist Animal Shelter", "Kollam");
    }

    public Parent getView() {
        // 🐾 Header
        Label header = new Label("🐾 Pets at CoExist Animal Shelter (Kollam)");
        header.setFont(new Font("Segoe UI", 22));
        header.setStyle("-fx-font-weight: bold; -fx-text-fill: #2e7d32;");

        // 📋 Display area
        displayArea = new TextArea();
        displayArea.setEditable(false);
        displayArea.setPrefHeight(350);
        displayArea.setWrapText(true);
        displayArea.setStyle("""
            -fx-control-inner-background: #f0fff0;
            -fx-border-color: #66bb6a;
            -fx-border-radius: 10;
            -fx-background-radius: 10;
            -fx-font-size: 14px;
            -fx-padding: 10;
        """);

        VBox displayBox = new VBox(displayArea);
        displayBox.setPadding(new Insets(15));
        displayBox.setStyle("""
            -fx-background-color: white;
            -fx-background-radius: 10;
            -fx-border-color: #c8e6c9;
            -fx-border-radius: 10;
            -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 3);
        """);

        // 🐕 Add Pet section
        TextField nameField = new TextField();
        nameField.setPromptText("Pet Name");

        TextField typeField = new TextField();
        typeField.setPromptText("Pet Type (Dog, Cat, etc.)");

        TextField ageField = new TextField();
        ageField.setPromptText("Age");

        Button addButton = new Button("➕ Add Pet");
        addButton.setStyle("-fx-background-color: #81c784; -fx-text-fill: white; -fx-font-weight: bold;");
        addButton.setOnAction(e -> {
            try {
                String name = nameField.getText();
                String type = typeField.getText();
                int age = Integer.parseInt(ageField.getText());

                Pet pet = new Pet(name, type, age);
                shelter.addPet(pet);
                updateDisplay();

                nameField.clear();
                typeField.clear();
                ageField.clear();
            } catch (NumberFormatException ex) {
                showAlert("Error", "Age must be a number!");
            }
        });

        VBox addSection = new VBox(8,
                new Label("Add a Pet:"), nameField, typeField, ageField, addButton);
        addSection.setPadding(new Insets(15));
        addSection.setStyle("-fx-background-color: #e8f5e9; -fx-border-radius: 10; -fx-background-radius: 10;");

        // 🐾 Adopt Pet section
        TextField adoptNameField = new TextField();
        adoptNameField.setPromptText("Pet Name to Adopt");

        Button adoptButton = new Button("❤️ Adopt Pet");
        adoptButton.setStyle("-fx-background-color: #ef5350; -fx-text-fill: white; -fx-font-weight: bold;");
        adoptButton.setOnAction(e -> {
            String petName = adoptNameField.getText();
            shelter.adoptPet(petName);
            updateDisplay();
            adoptNameField.clear();
        });

        VBox adoptSection = new VBox(8,
                new Label("Adopt a Pet:"), adoptNameField, adoptButton);
        adoptSection.setPadding(new Insets(15));
        adoptSection.setStyle("-fx-background-color: #ffebee; -fx-border-radius: 10; -fx-background-radius: 10;");

        // 📋 List Pets button
        Button listButton = new Button("📋 List Pets");
        listButton.setStyle("-fx-background-color: #64b5f6; -fx-text-fill: white; -fx-font-weight: bold;");
        listButton.setOnAction(e -> updateDisplay());

        HBox actions = new HBox(25, addSection, adoptSection, listButton);
        actions.setPadding(new Insets(10));

        VBox root = new VBox(20, header, displayBox, actions);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-font-family: 'Segoe UI'; -fx-background-color: #fafafa;");

        updateDisplay();
        return root;
    }

    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("🐾 Pets in ").append(shelter.getName())
                .append(" (").append(shelter.getLocation()).append("):\n\n");

        if (shelter.getPets().isEmpty()) {
            sb.append("No pets available for adoption.\n");
        } else {
            for (Pet pet : shelter.getPets()) {
                sb.append("• ").append(pet).append("\n");
            }
        }
        displayArea.setText(sb.toString());
        displayArea.positionCaret(displayArea.getText().length()); // auto-scroll to bottom
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }
}
