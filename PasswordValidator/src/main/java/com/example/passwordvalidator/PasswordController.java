package com.example.passwordvalidator;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.paint.Color;

public class PasswordController {

    private static final int    MIN_LENGTH      = 8;
    private static final String DIGIT_PATTERN   = ".*\\d.*";
    private static final String SPECIAL_PATTERN = ".*[!@#$%^&*()].*";

    private static final String MSG_TOO_SHORT  = "Password must be 8 characters long";
    private static final String MSG_NO_DIGIT   = "Password must contain at least one digit";
    private static final String MSG_NO_SPECIAL = "Password must contain at least one special character";
    private static final String MSG_VALID      = "Password is valid";

    @FXML private PasswordField passwordTextField;
    @FXML private Label statusLabel;

    @FXML
    public void initialize() {
        passwordTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                validatePassword(newValue);
            }
        });
    }

    private void validatePassword(String password) {
        if (password.length() < MIN_LENGTH) {
            setStatus(MSG_TOO_SHORT, Color.RED);
            return;
        }

        if (!password.matches(DIGIT_PATTERN)) {
            setStatus(MSG_NO_DIGIT, Color.RED);
            return;
        }

        if (!password.matches(SPECIAL_PATTERN)) {
            setStatus(MSG_NO_SPECIAL, Color.RED);
            return;
        }

        setStatus(MSG_VALID, Color.GREEN);
    }

    private void setStatus(String message, Color color) {
        statusLabel.setText(message);
        statusLabel.setTextFill(color);
    }
}