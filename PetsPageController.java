package com.example.coexist.Shelter;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class PetsPageController {

    @FXML
    private VBox petsContainer;

    @FXML
    public void initialize() {
        PetAdoptionView adoptionView = new PetAdoptionView();
        petsContainer.getChildren().add(adoptionView.getView());
    }
}

