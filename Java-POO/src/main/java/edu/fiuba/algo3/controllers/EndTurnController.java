package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.model.CardsContainer.Hand;
import edu.fiuba.algo3.model.Game;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Round;
import edu.fiuba.algo3.views.audio.AudioManager;
import edu.fiuba.algo3.views.scenes.ChangeRoundScene;
import edu.fiuba.algo3.views.scenes.ChangeTurnScene;
import edu.fiuba.algo3.views.scenes.EndGameScene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class EndTurnController {
    private Game game;
    private Stage stage;

    public EndTurnController(Game game, Stage stage) {
        this.game = game;
        this.stage = stage;
        this.clickedEndTurn(stage);
    }

    private void clickedEndTurn(Stage stage) {

        AudioManager.getInstance().play("click");
        Round currentRound = game.getCurrentRound();
        System.out.println("Por ahora se clickeo el turn controller por: "+ game.getCurrentRound().getCurrentPlayer().getName());

        currentRound.playerPassTurn();

        System.out.println("El jugador actual:    "+ game.getCurrentRound().getCurrentPlayer().getName() + game.getCurrentRound().getCurrentPlayer().getRoundsWon());
        System.out.println("El jugador contrario: "+ game.getCurrentRound().getOponentPlayer().getName() + game.getCurrentRound().getOponentPlayer().getRoundsWon());


        if(currentRound.isOver()){


            Player roundwinner = currentRound.roundWinner(); //actualizamos antes

            if(game.gameOver()){
                System.out.println("The game is over");
                // por el tema del empate ( hay empate cuando el ganador es nulo )
                if(game.getWinner() != null){
                    System.out.println("The game is over, ganador: " + game.getWinner().getName());
                }
                stage.setScene(new EndGameScene(stage, game.getWinner()).getScene());
                return;
            }
            stage.setScene(new ChangeRoundScene(stage, game, roundwinner).getScene());
            game.startNewRound();
        }
        else{
            stage.setScene(new ChangeTurnScene(stage, game).getScene());
        }


    }

    // anda pero al cambiar la escena no lo muestra, checkear que ande cuando en vez de cambiar la escena se actualiza el board con el otro jugador
    private void checkHand(Hand hand){
        if (hand.getCards().isEmpty()){
            new AlertController().showAlert("Te has quedado sin cartas, solo podes cambiar el turno", Alert.AlertType.WARNING);
        }
        System.out.println("te quedaste sin cartas");
    }


}
