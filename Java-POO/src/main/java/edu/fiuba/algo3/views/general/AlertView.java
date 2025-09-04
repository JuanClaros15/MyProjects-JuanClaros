package edu.fiuba.algo3.views.general;

import javafx.scene.control.Alert;

public class AlertView {

    public static void showAlert(String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle("Game Alert");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
