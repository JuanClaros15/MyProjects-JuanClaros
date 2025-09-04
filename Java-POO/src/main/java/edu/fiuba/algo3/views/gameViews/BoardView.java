package edu.fiuba.algo3.views.gameViews;

import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Card;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.Section;
import edu.fiuba.algo3.views.cards.UnitCardView;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Stream;

public class BoardView extends VBox {
    private Board board;
    private Player player1;
    private Player player2;

    public BoardView(Board board, Player player1, Player player2) {
        this.board = board;
        this.player1 = player1;
        this.player2 = player2;
        this.setSpacing(5);
        this.setAlignment(Pos.CENTER);
        this.setFillWidth(true);
        renderBoard();
    }

    public void updateBoard(){
        renderBoard();
    }

    private void renderBoard() {
        this.getChildren().clear();

        // Invertimos las secciones del jugador 2
        var seccionesJugador2 = board.getSections(player2);
        var seccionesJugador2Invertidas = new java.util.ArrayList<>(seccionesJugador2);
        java.util.Collections.reverse(seccionesJugador2Invertidas);

        Stream.concat(
                        seccionesJugador2Invertidas.stream(),
                        board.getSections(player1).stream()
                )
                .map(this::createSections)
                .forEach(this.getChildren()::add);
    }

    private @NotNull HBox createSections(@NotNull Section section) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER);
        row.setStyle("-fx-border-color: #654321;");
        row.setMinHeight(70);
        row.setPrefHeight(70);
        row.setMaxHeight(Double.MAX_VALUE);
        HBox.setHgrow(row, Priority.ALWAYS);


        boolean isPlayer1 = board.getSections(player1).contains(section);
        String sectionType = section.getClass().getSimpleName();



        String path = "/images/" + sectionType + (isPlayer1 ? "_own.png" : "_enemy.png");
        java.net.URL imageUrl = getClass().getResource(path);

        if (imageUrl == null) {
            System.err.println("No se encontró la imagen: " + path);
        } else {
            javafx.scene.image.Image image = new javafx.scene.image.Image(imageUrl.toExternalForm());
            BackgroundImage backgroundImage = new BackgroundImage(
                    image,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, false, true)
            );
            row.setBackground(new Background(backgroundImage));
        }


        for (Unit card : section.getUnits()) {
            UnitCardView cardView = new UnitCardView(card);
            cardView.setScore(card.getScore());
            cardView.unitViewInBoard();
            row.getChildren().add(cardView);
        }

        return row;
    }


}
