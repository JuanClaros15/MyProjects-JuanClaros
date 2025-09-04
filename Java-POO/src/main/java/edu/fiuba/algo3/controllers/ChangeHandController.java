package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.model.Game;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.views.audio.AudioManager;
import edu.fiuba.algo3.views.scenes.GameScene;
import javafx.stage.Stage;

public class ChangeHandController {

    public ChangeHandController(Game game, Stage stage) {

        Player jugador = game.getCurrentRound().getCurrentPlayer();
        jugador.endInitialRound();
        jugador.replaceCards(jugador.getHand().getCards());
        AudioManager.getInstance().play("cards");
        stage.setScene(new GameScene(stage, game).getScene());

    }
}
