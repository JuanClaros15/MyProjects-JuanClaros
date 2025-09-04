package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.model.Card.Card;
import edu.fiuba.algo3.model.Card.Modifier.*;
import edu.fiuba.algo3.model.Card.Special.MoraleBoost;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.CardsContainer.Hand;
import edu.fiuba.algo3.model.Game;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.views.audio.AudioManager;
import edu.fiuba.algo3.views.gameViews.BoardView;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import edu.fiuba.algo3.views.scenes.ChangeTurnScene;

public class PlayCardController {

    private final Card card;
    private final Game game;
    private final Stage stage;
    private final Player player;
    private ModifierController modifierController = new ModifierController();
    private BoardView boardView;


    public PlayCardController(Card card, Game game, Stage stage, BoardView boardView) {
        this.card = card;
        this.game = game;
        this.stage = stage;
        this.boardView = boardView;
        game.getCurrentRound().getCurrentPlayer().endInitialRound();
        this.player = game.getCurrentRound().getCurrentPlayer();
        game.getCurrentRound().getCurrentPlayer().getHand().removeSpecificCard(card);

        AudioManager.getInstance().play("click");

        player.playCard(card, game.getBoard());

        if (card instanceof Unit) {
            showModifiers((Unit)card);
        }
        boardView.updateBoard();
        stage.setScene(new ChangeTurnScene(stage, game).getScene());
    }

    public void showModifiers(Unit card){
        Modifier mod = card.getModifier();

        if (mod instanceof AffectedByPassive) {
            modifierController.showApplyPassiveToPlayer((AffectedByPassive) mod);
        }

        if (mod instanceof Spy){
            modifierController.showApplySpyToPlayer();
        }
    }

}
