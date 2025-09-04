package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.views.general.AlertView;
import javafx.scene.control.Alert;
import edu.fiuba.algo3.views.audio.AudioManager;

public class AlertController {

    private static AlertController instance;
    private AlertView alertaView = new AlertView();

    public static AlertController getInstance() {

        if (instance == null) {
            instance = new AlertController();
        }
        return instance;
    }

    public void showAlert(String message, Alert.AlertType type) {

        alertaView.showAlert(message, type);
    }


}
