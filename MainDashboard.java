package com.example.coexist;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainDashboard extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/coexist/MainDashboard.fxml"));
        Parent root = loader.load();

        primaryStage.setTitle("CoExist - Main Dashboard");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    // ✅ Use new Stage for Pet Adoption — no Application.launch()
    public void openPetAdoption() {
        Platform.runLater(() -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/coexist/PetAdoption.fxml"));
                Parent root = loader.load();
                Stage stage = new Stage();
                stage.setTitle("Pet Adoption");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // ✅ Use new Stage for Volunteer Management
    public void openVolunteerModule() {
        Platform.runLater(() -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/coexist/Volunteer.fxml"));
                Parent root = loader.load();
                Stage stage = new Stage();
                stage.setTitle("Volunteer Management");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // ✅ Use new Stage for Awareness & Education
    public void openAwarenessModule() {
        Platform.runLater(() -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/coexist/AwarenessModule.fxml"));
                Parent root = loader.load();
                Stage stage = new Stage();
                stage.setTitle("Awareness & Education");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // ✅ Use new Stage for Abuse Reporting
    public void openAbuseReport() {
        Platform.runLater(() -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/coexist/AbuseReport.fxml.fxml"));
                Parent root = loader.load();
                Stage stage = new Stage();
                stage.setTitle("Report Animal Abuse");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // 🚀 Main entry point — launch only ONCE
    public static void main(String[] args) {
        launch(args);
    }
}
