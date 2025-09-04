package edu.fiuba.algo3.views.cards;

import edu.fiuba.algo3.model.Card.Card;
import edu.fiuba.algo3.model.Card.Special.Special;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.CardsContainer.Hand;
import edu.fiuba.algo3.views.audio.AudioManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.transform.Translate;

import java.util.List;

public class HandView extends HBox {

    private Card selectedCard;

    public HandView(Hand hand) {
        List<Card> cards = hand.getCards();

        setSpacing(6);
        setPadding(new Insets(10));
        setAlignment(Pos.CENTER);

        for (Card card : cards) {
            Region cardView;

            if (card.isSpecial()) {
                cardView = new SpecialCardView((Special) card);
            } else {
                cardView = new UnitCardView((Unit) card);
            }

            styleCardInteraction(cardView, card);
            getChildren().add(cardView);
        }
    }

    private void styleCardInteraction(Region cardView, Card card) {
        DropShadow hoverShadow = new DropShadow();
        hoverShadow.setRadius(12);

        cardView.setOnMouseEntered(e -> {

            cardView.setScaleX(1.1);
            cardView.setScaleY(1.1);
            cardView.setCursor(Cursor.HAND);
            cardView.setEffect(hoverShadow);
        });

        cardView.setOnMouseExited(e -> {

            cardView.setScaleX(1.0);
            cardView.setScaleY(1.0);
            cardView.setEffect(null);
            if (selectedCard != card) {
                cardView.getTransforms().clear();
            }
        });

        cardView.setOnMouseClicked((MouseEvent e) -> {
            AudioManager.getInstance().play("card_select");
            for (javafx.scene.Node node : getChildren()) {
                node.getTransforms().clear();
            }
            selectedCard = card;
            cardView.getTransforms().add(new Translate(0, -15));
        });
    }

    public Card getSelectedCard() {
        return selectedCard;
    }
}
