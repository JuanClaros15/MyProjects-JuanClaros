package edu.fiuba.algo3.views.gameViews;

import edu.fiuba.algo3.model.Player;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import edu.fiuba.algo3.model.Game;

public class PlayerView extends VBox {
    private Game game;
    private Player player;
    private Label nombreLabel;
    private Label estrellasLabel;
    private int lifes;
    private int score;
    private String scoreText;
    private Label scoreLabel;

    public PlayerView(Player player, Game game) {
        this.player = player;
        this.game = game;

        nombreLabel = new Label(player.getName());
        nombreLabel.setFont(new Font("Arial", 42));
        nombreLabel.setStyle("-fx-fill: #cdc7bd; -fx-text-fill: white;");

        DropShadow dropShadow = new DropShadow(25, Color.BLACK);

        nombreLabel.setEffect(dropShadow);


        ImageView avatarView = new ImageView();
        try {
            String imagePath = player.getAvatarImageStringPath();
            Image avatarImage = new Image(getClass().getResource(imagePath).toExternalForm());
            avatarView.setImage(avatarImage);
        } catch (Exception e) {
            System.out.println("No se pudo cargar el avatar del jugador: " + e.getMessage());
        }
        avatarView.setFitWidth(160);
        avatarView.setFitHeight(200);
        avatarView.setPreserveRatio(true);
        avatarView.setSmooth(true);

        score = game.getBoard().getPlayerScore(player).getValue();
        scoreText = String.valueOf(score);
        scoreLabel = new Label(scoreText);
        scoreLabel.setFont(new Font("Arial", 48));
        scoreLabel.setStyle("-fx-fill: #cdc7bd; -fx-text-fill: white;");
        scoreLabel.setEffect(dropShadow);

        lifes = player.getLifes();
        StringBuilder estrellas = new StringBuilder();
        for (int i = 0; i < lifes; i++) {
            estrellas.append("⭐");
        }

        estrellasLabel = new Label(estrellas.toString());
        estrellasLabel.setFont(new Font("Arial", 58));
        estrellasLabel.setStyle("-fx-fill: #cdc7bd; -fx-text-fill: white;");
        estrellasLabel.setEffect(dropShadow);

        VBox datos = new VBox(nombreLabel, scoreLabel, estrellasLabel);
        datos.setSpacing(5);
        datos.setAlignment(Pos.CENTER);

        if (game.getCurrentRound().getCurrentPlayer() != player) {
            this.setOpacity(0.3);
            avatarView.setFitWidth(140);
            avatarView.setFitHeight(180);
        } else {
            this.setOpacity(1.0);
            avatarView.setFitWidth(200);
            avatarView.setFitHeight(250);
            avatarView.setEffect(new DropShadow(30, Color.WHITE));
        }

        this.setAlignment(Pos.CENTER);
        this.setSpacing(10);
        this.getChildren().addAll(avatarView, datos);
    }
}
