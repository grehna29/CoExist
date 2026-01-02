package com.example.coexist.Shelter;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class VolunteersPageController {

    @FXML
    private VBox volunteerContainer;

    @FXML
    public void initialize() {
        VolunteerManagementView volunteerView = new VolunteerManagementView();
        volunteerContainer.getChildren().add(volunteerView.getView());
    }
}

