package edu.fiuba.algo3.views.cards;

import edu.fiuba.algo3.model.Card.Unit.Unit;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class UnitCardView extends StackPane {

    private final Label pointsLabel;

    public UnitCardView(Unit card) {

        // Background
        VBox cardBody = new VBox(2);
        cardBody.setAlignment(Pos.CENTER);
        cardBody.setPadding(new Insets(10));
        cardBody.setPrefSize(90, 90);
        cardBody.setBackground(new Background(new BackgroundFill(Color.BEIGE, new CornerRadii(5), Insets.EMPTY)));
        cardBody.setBorder(new Border(new BorderStroke(Color.DARKGRAY, BorderStrokeStyle.SOLID, new CornerRadii(5), BorderWidths.DEFAULT)));

        Label nameLabel = new Label(card.getName());
        nameLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 8;");

        this.pointsLabel = new Label(String.valueOf(card.getScore()));
        pointsLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 9; -fx-text-fill: white;");
        pointsLabel.setBackground(new Background(new BackgroundFill(Color.DARKRED, new CornerRadii(3), Insets.EMPTY)));
        pointsLabel.setPadding(new Insets(2));


        // routes images
        String modifierRoute = String.valueOf(getClass().getResource("/images/" + card.getModifier().getClass().getSimpleName() + ".png"));
        String sectionRoute = String.valueOf(getClass().getResource("/images/" + card.getType() + ".png"));

        Image modifierImage = new Image(modifierRoute);
        Image sectionImage = new Image(sectionRoute);


        ImageView modifierIcon = new ImageView(modifierImage);
        ImageView sectionIcon = new ImageView(sectionImage);

        modifierIcon.setFitHeight(14);
        modifierIcon.setFitWidth(14);
        sectionIcon.setFitHeight(14);
        sectionIcon.setFitWidth(14);


        VBox iconsBox = new VBox(2, modifierIcon, sectionIcon);
        iconsBox.setAlignment(Pos.TOP_LEFT);
        iconsBox.setPadding(new Insets(3));

        StackPane.setAlignment(iconsBox, Pos.TOP_LEFT);


        // points

        StackPane.setAlignment(pointsLabel, Pos.TOP_RIGHT);
        StackPane.setMargin(pointsLabel, new Insets(3));

        //card name
        cardBody.getChildren().addAll(nameLabel);

        this.getChildren().addAll(cardBody, iconsBox, pointsLabel);
    }

    public void setScore(int newScore) {
        pointsLabel.setText(String.valueOf(newScore));
    }

        public void unitViewInBoard(){
        setHeight(10);
        setWidth(10);
    }

}

