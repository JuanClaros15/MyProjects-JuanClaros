package edu.fiuba.algo3.views.cards;

import edu.fiuba.algo3.model.Card.Special.Special;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class SpecialCardView extends StackPane {

    public SpecialCardView(Special card) {

        Label nameLabel = new Label(card.getName());
        Label effectLabel = new Label(card.getDespcription());

        VBox content = new VBox(2);
        content.setPadding(new Insets(10));
        content.setAlignment(Pos.CENTER);
        content.setPrefSize(90, 90);
        content.setBackground(new Background(new BackgroundFill(Color.LIGHTSTEELBLUE, new CornerRadii(5), Insets.EMPTY)));
        content.setBorder(new Border(new BorderStroke(Color.DARKBLUE, BorderStrokeStyle.SOLID, new CornerRadii(5), BorderWidths.DEFAULT)));

        nameLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 8;");
        effectLabel.setWrapText(true);
        effectLabel.setStyle("-fx-font-size: 8; -fx-text-alignment: center;");

        content.getChildren().addAll(nameLabel, effectLabel);

        // special image
        String specialRoute = String.valueOf(getClass().getResource("/images/" + card.getClass().getSimpleName() + ".png"));
        Image specialImage = new Image(specialRoute);
        ImageView specialIcon = new ImageView(specialImage);

        specialIcon.setFitHeight(14);
        specialIcon.setFitWidth(14);

        VBox iconBox = new VBox(specialIcon);
        iconBox.setAlignment(Pos.TOP_LEFT);
        iconBox.setPadding(new Insets(3));

        StackPane.setAlignment(iconBox, Pos.TOP_LEFT);

        this.getChildren().addAll(content, iconBox);
    }
}

