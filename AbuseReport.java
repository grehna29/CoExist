package com.example.coexist.abuse;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;

public class AbuseReport {

    @FXML private TextField locationField;
    @FXML private TextArea descriptionArea;
    @FXML private Button uploadBtn;
    @FXML private ImageView imageView;
    @FXML private Button submitBtn;

    private File selectedImage;

    @FXML
    public void initialize() {
        uploadBtn.setOnAction(e -> chooseImage());
        submitBtn.setOnAction(e -> submitReport());
    }

    private void chooseImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select an image");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif")
        );
        Stage stage = (Stage) uploadBtn.getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            selectedImage = file;
            imageView.setImage(new Image(file.toURI().toString()));
        }
    }

    private void submitReport() {
        String location = locationField.getText().trim();
        String description = descriptionArea.getText().trim();

        if (location.isEmpty() || description.isEmpty()) {
            showAlert("Please fill in all fields!");
            return;
        }

        System.out.println("Abuse Report Submitted:");
        System.out.println("Location: " + location);
        System.out.println("Description: " + description);
        System.out.println("Image: " + (selectedImage != null ? selectedImage.getAbsolutePath() : "No image"));

        showAlert("Report submitted successfully!");
        clearForm();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Animal Abuse Report");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearForm() {
        locationField.clear();
        descriptionArea.clear();
        imageView.setImage(null);
        selectedImage = null;
    }
}