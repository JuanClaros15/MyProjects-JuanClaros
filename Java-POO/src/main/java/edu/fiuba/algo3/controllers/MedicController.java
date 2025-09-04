package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.CardSelector;
import edu.fiuba.algo3.views.gameViews.MedicView;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.util.List;

public class MedicController implements CardSelector {



    @Override
    public Unit select(List<Unit> discardUnits) {


        if (discardUnits == null || discardUnits.isEmpty()) {
            AlertController alert = new AlertController();
            alert.showAlert("No hay cartas disponibles para elegir, se procede a jugar el medico", Alert.AlertType.INFORMATION);
            return null;
        }
        else{

            MedicView medicView = new MedicView(discardUnits);
            Scene scene = new Scene(medicView);
            Stage stage = new Stage();
            stage.initStyle(StageStyle.UNDECORATED);

            stage.setScene(scene);
            stage.setTitle("Revivir carta");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            return medicView.getSelectedCard();
        }

    }
}
