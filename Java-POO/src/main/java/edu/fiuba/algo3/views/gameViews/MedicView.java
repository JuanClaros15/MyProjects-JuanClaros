package edu.fiuba.algo3.views.gameViews;

import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.views.cards.UnitCardView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.util.List;


public class MedicView extends VBox {

    private Unit selectedCard = null;

    public MedicView(List<Unit> discardUnits) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER);
        this.setSpacing(10);
        this.setPadding(new Insets(20));
        this.getChildren().add(new Label("Elige una carta para revivir:"));
        this.getChildren().add(row);

        for (Unit card : discardUnits) {
            UnitCardView cardView = new UnitCardView(card);
            cardView.setOnMouseClicked(e -> {
                selectedCard = card;
                Stage stage = (Stage) this.getScene().getWindow();
                stage.close();
            });

            row.getChildren().add(cardView);
        }
    }

    public Unit getSelectedCard() {
        return selectedCard;
    }
}

