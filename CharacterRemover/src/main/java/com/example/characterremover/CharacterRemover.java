package com.example.characterremover;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CharacterRemover extends Application {

    private static final String ORIGINAL_TEXT = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Character Remover");

        // Label
        Label textLabel = new Label(ORIGINAL_TEXT);
        textLabel.setId("textLabel");

        // Checkboxes
        CheckBox vowelCheckbox = new CheckBox("Vowels");
        vowelCheckbox.setId("vowelCheckbox");

        CheckBox consonantCheckbox = new CheckBox("Consonants");
        consonantCheckbox.setId("consonantCheckbox");

        CheckBox numberCheckbox = new CheckBox("Numbers");
        numberCheckbox.setId("numberCheckbox");

        // Buttons
        Button removeButton = new Button("Remove");
        removeButton.setId("removeButton");
        removeButton.setPrefWidth(80);

        Button restoreButton = new Button("Restore");
        restoreButton.setId("restoreButton");
        restoreButton.setPrefWidth(80);

        // Remove button logic
        removeButton.setOnAction(e -> {
            String current = textLabel.getText();
            StringBuilder result = new StringBuilder();

            for (char c : current.toCharArray()) {
                boolean remove = false;

                if (vowelCheckbox.isSelected() && isVowel(c)) {
                    remove = true;
                }
                if (consonantCheckbox.isSelected() && isConsonant(c)) {
                    remove = true;
                }
                if (numberCheckbox.isSelected() && Character.isDigit(c)) {
                    remove = true;
                }

                if (!remove) {
                    result.append(c);
                }
            }

            textLabel.setText(result.toString());
        });

        // Restore button logic
        restoreButton.setOnAction(e -> textLabel.setText(ORIGINAL_TEXT));

        // Checkboxes row
        HBox checkboxRow = new HBox(20, vowelCheckbox, consonantCheckbox, numberCheckbox);
        checkboxRow.setAlignment(Pos.CENTER);

        // Layout
        VBox root = new VBox(15, textLabel, checkboxRow, removeButton, restoreButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20, 40, 20, 40));

        Scene scene = new Scene(root, 400, 220);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private boolean isVowel(char c) {
        return "AEIOUaeiou".indexOf(c) >= 0;
    }

    private boolean isConsonant(char c) {
        return Character.isLetter(c) && !isVowel(c);
    }

    public static void main(String[] args) {
        launch(args);
    }
}