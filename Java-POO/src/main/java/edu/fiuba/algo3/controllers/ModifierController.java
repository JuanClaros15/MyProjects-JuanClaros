package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.model.Card.Modifier.AffectedByPassive;
import edu.fiuba.algo3.model.Card.Modifier.Modifier;
import javafx.scene.control.Alert;

public class ModifierController {

    private AlertController alert = new AlertController();

    public void showApplyPassiveToPlayer(AffectedByPassive modifier){


        if(modifier.notifyApply()) {
            alert.showAlert("Se ha aplicado el modificador a la seccion", Alert.AlertType.CONFIRMATION);
        }
    }


    public void showApplySpyToPlayer(){
        alert.showAlert("espia utilizado, se agregan 2 cartas del mazo", Alert.AlertType.CONFIRMATION);
    }




}
