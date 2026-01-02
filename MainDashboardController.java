package com.example.coexist;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import java.io.IOException;

public class MainDashboardController {

    @FXML private StackPane contentArea;
    @FXML private Button homeBtn, petsBtn, sheltersBtn, volunteersBtn, eventsBtn, abuseBtn, awarenessBtn, logoutBtn;

    @FXML
    private void initialize() {
        loadContent("WelcomePage.fxml");

        homeBtn.setOnAction(e -> loadContent("HomePage.fxml"));
        petsBtn.setOnAction(e -> loadContent("PetsPage.fxml"));
        sheltersBtn.setOnAction(e -> loadContent("SheltersPage.fxml"));
        volunteersBtn.setOnAction(e -> loadContent("VolunteersPage.fxml"));
        eventsBtn.setOnAction(e -> loadContent("EventsPage.fxml"));
        abuseBtn.setOnAction(e -> loadContent("AbuseReport.fxml"));
        awarenessBtn.setOnAction(e -> loadContent("AwarenessModule.fxml"));
        logoutBtn.setOnAction(e -> loadContent("Login.fxml"));
    }

    private void loadContent(String fxmlFile) {
        try {
            Parent content = FXMLLoader.load(getClass().getResource("/com/example/coexist/" + fxmlFile));
            contentArea.getChildren().setAll(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
