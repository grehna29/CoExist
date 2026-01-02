package com.example.coexist;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HomeController {

    @FXML
    private void goToDashboard() {
        try {
            Stage stage = (Stage) new javafx.scene.control.Button().getScene().getWindow();
        } catch (Exception ignored) {}

        try {
            Stage stage = (Stage) javafx.stage.Window.getWindows().stream()
                    .filter(Window -> Window.isShowing())
                    .findFirst()
                    .orElse(null);

            if (stage != null) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/coexist/MainDashboard.fxml"));
                Scene scene = new Scene(loader.load(), 1000, 700);
                stage.setScene(scene);
                stage.setTitle("CoExist Dashboard");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

