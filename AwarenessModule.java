package com.example.coexist.donations;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Region;

import java.util.ArrayList;
import java.util.List;

public class AwarenessModule {

    @FXML
    private VBox rootVBox;

    private List<AwarenessTopic> topics = new ArrayList<>();

    @FXML
    public void initialize() {
        loadTopics();

        for (AwarenessTopic topic : topics) {
            VBox card = new VBox(8);
            card.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #ccc; "
                    + "-fx-border-radius: 8; -fx-background-radius: 8; -fx-effect: dropshadow(gaussian, #ddd, 3, 0, 0, 1);");

            Label titleLabel = new Label(topic.getTitle());
            titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16;");

            TextArea bodyArea = new TextArea(getPreview(topic.getBody()));
            bodyArea.setWrapText(true);
            bodyArea.setEditable(false);
            bodyArea.setPrefRowCount(6);
            bodyArea.setMinHeight(120);
            bodyArea.setMaxWidth(600);
            bodyArea.setStyle("-fx-font-size: 13; -fx-control-inner-background: #fefefe;");

            Button toggleBtn = new Button("Read more");
            toggleBtn.setStyle("-fx-background-color: #3c8dbc; -fx-text-fill: white; -fx-font-weight: bold; "
                    + "-fx-background-radius: 6; -fx-cursor: hand;");
            toggleBtn.setOnAction(e -> {
                if (toggleBtn.getText().equals("Read more")) {
                    bodyArea.setText(topic.getBody());
                    toggleBtn.setText("Show less");
                } else {
                    bodyArea.setText(getPreview(topic.getBody()));
                    toggleBtn.setText("Read more");
                }
            });

            card.getChildren().addAll(titleLabel, bodyArea, toggleBtn);
            rootVBox.getChildren().add(card);
        }
    }


    private void loadTopics() {
        topics.add(new AwarenessTopic(1, "How to adopt responsibly",
                "Adopting a pet is a lifelong commitment. Before bringing one home:\n"
                        + "• Visit the shelter and spend time understanding the animal’s behavior.\n"
                        + "• Ensure your home and family are ready for a pet.\n"
                        + "• Prepare food, bedding, and other essentials beforehand.\n"
                        + "• Schedule regular veterinary checkups and vaccinations.\n"
                        + "• Remember — adoption means care, patience, and unconditional love."));

        topics.add(new AwarenessTopic(2, "First aid basics for strays",
                "If you find an injured stray, stay calm and follow these steps:\n"
                        + "• Ensure your safety before approaching the animal.\n"
                        + "• Stop bleeding by applying gentle pressure with a clean cloth.\n"
                        + "• Avoid using human medicines — they can be toxic.\n"
                        + "• Keep the animal warm and quiet until help arrives.\n"
                        + "• Contact a nearby vet, animal shelter, or rescue group immediately."));

        topics.add(new AwarenessTopic(3, "Reporting animal abuse",
                "If you witness cruelty or neglect, act responsibly:\n"
                        + "• Record details — location, time, and nature of abuse.\n"
                        + "• Capture photos or videos only if it’s safe to do so.\n"
                        + "• Avoid confronting the abuser directly.\n"
                        + "• Report the case to the police, local NGO, or Animal Welfare Board.\n"
                        + "• Stay in touch with rescuers to ensure the animal receives care and protection."));
    }


    private String getPreview(String text) {
        return text.length() > 60 ? text.substring(0, 60) + "..." : text;
    }
}