package com.example.coexist.Shelter;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PetAdoption extends Application {
    private Shelter shelter;
    private TextArea displayArea;

    @Override
    public void start(Stage primaryStage) {
        shelter = new Shelter("Co-exist", "Kollam");

        primaryStage.setTitle("🐾 Pet Adoption Shelter - " + shelter.getName());

        // Display Area
        displayArea = new TextArea();
        displayArea.setEditable(false);
        displayArea.setPrefHeight(200);

        // Input Fields for Adding Pets
        TextField nameField = new TextField();
        nameField.setPromptText("Pet Name");

        TextField typeField = new TextField();
        typeField.setPromptText("Pet Type (Dog, Cat, etc.)");

        TextField ageField = new TextField();
        ageField.setPromptText("Age");

        Button addButton = new Button("➕ Add Pet");
        addButton.setOnAction(e -> {
            try {
                String name = nameField.getText();
                String type = typeField.getText();
                int age = Integer.parseInt(ageField.getText());

                Pet pet = new Pet(name, type, age);
                shelter.addPet(pet);
                updateDisplay();

                // Clear fields
                nameField.clear();
                typeField.clear();
                ageField.clear();
            } catch (NumberFormatException ex) {
                showAlert("Error", "Age must be a number!");
            }
        });

        // Adoption Section
        TextField adoptNameField = new TextField();
        adoptNameField.setPromptText("Pet Name to Adopt");

        Button adoptButton = new Button("Adopt Pet");
        adoptButton.setOnAction(e -> {
            String petName = adoptNameField.getText();
            shelter.adoptPet(petName);
            updateDisplay();
            adoptNameField.clear();
        });

        // List Pets Button
        Button listButton = new Button("📋 List Pets");
        listButton.setOnAction(e -> updateDisplay());

        // Layouts
        VBox addSection = new VBox(10,
                new Label("Add a Pet:"), nameField, typeField, ageField, addButton);
        addSection.setPadding(new Insets(10));
        addSection.setStyle("-fx-background-color: #e8f5e9; -fx-border-radius: 10;");

        VBox adoptSection = new VBox(10,
                new Label("Adopt a Pet:"), adoptNameField, adoptButton);
        adoptSection.setPadding(new Insets(10));
        adoptSection.setStyle("-fx-background-color: #ffebee; -fx-border-radius: 10;");

        HBox actions = new HBox(20, addSection, adoptSection, listButton);
        actions.setPadding(new Insets(10));

        VBox root = new VBox(15, displayArea, actions);
        root.setPadding(new Insets(15));
        root.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 14;");

        Scene scene = new Scene(root, 650, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Update display area with current pets
    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pets in ").append(shelter.getName())
                .append(" (").append(shelter.getLocation()).append("):\n\n");

        if (shelter.getPets().isEmpty()) {
            sb.append("No pets available.\n");
        } else {
            for (Pet pet : shelter.getPets()) {
                sb.append(pet).append("\n");
            }
        }
        displayArea.setText(sb.toString());
    }

    // Helper for error popups
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}