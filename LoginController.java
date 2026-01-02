package com.example.coexist;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;

public class LoginController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label statusLabel;

    private int attemptCount = 0;

    @FXML
    private void initialize() {
        // Handle login button action
        statusLabel.setText("");
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.equals("user1") && password.equals("1234")) {
            loadHomePage();
        } else {
            attemptCount++;
            int remaining = 3 - attemptCount;
            if (remaining > 0) {
                statusLabel.setText("Invalid credentials! Attempts left: " + remaining);
            } else {
                statusLabel.setText("❌ Max attempts reached. Exiting...");
                disableLogin();
            }
        }
    }

    private void disableLogin() {
        usernameField.setDisable(true);
        passwordField.setDisable(true);
    }

    private void loadHomePage() {
        try {
            Stage stage = (Stage) usernameField.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/coexist/HomePage.fxml"));
            Scene scene = new Scene(loader.load(), 800, 600);
            stage.setScene(scene);
            stage.setTitle("CoExist - Home");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
