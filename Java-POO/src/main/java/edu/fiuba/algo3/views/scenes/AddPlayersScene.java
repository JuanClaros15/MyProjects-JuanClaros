package edu.fiuba.algo3.views.scenes;

import edu.fiuba.algo3.controllers.AlertController;
import edu.fiuba.algo3.controllers.StartGameController;
import edu.fiuba.algo3.views.audio.AudioManager;
import edu.fiuba.algo3.views.general.ButtonView;
import edu.fiuba.algo3.views.general.TitleView;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class AddPlayersScene extends GeneralScene {

    private TextField playerOneInput;
    private TextField playerTwoInput;
    private ButtonView startButton;
    private String selectedAvatar1StringPath;
    private String selectedAvatar2StringPath;

    public AddPlayersScene(Stage stage) {
        super(stage);
    }

    @Override
    protected Pane createLayout() {
        AnchorPane root = new AnchorPane();

        VBox layoutVertical = new VBox(50);
        layoutVertical.setAlignment(Pos.CENTER);

        TitleView title = new TitleView("Añadir Jugadores", 70);

        HBox addPlayerBox = new HBox(80);
        addPlayerBox.setAlignment(Pos.CENTER);

        VBox playerOneBox = createPlayerBox("Jugador 1", playerOneInput = new TextField(), 1);
        VBox playerTwoBox = createPlayerBox("Jugador 2", playerTwoInput = new TextField(), 2);
        addPlayerBox.getChildren().addAll(playerOneBox, playerTwoBox);

        startButton = new ButtonView("Comenzar Juego");
        startButton.setMaxWidth(300);

        layoutVertical.getChildren().addAll(title, addPlayerBox, startButton);

        AnchorPane.setTopAnchor(layoutVertical, 50.0);
        AnchorPane.setLeftAnchor(layoutVertical, 50.0);
        AnchorPane.setRightAnchor(layoutVertical, 50.0);
        AnchorPane.setBottomAnchor(layoutVertical, 50.0);

        root.getChildren().add(layoutVertical);

        return root;
    }

    private VBox createPlayerBox(String titleText, TextField nameInput, int playerNumber) {
        Label title = new Label(titleText);
        title.setFont(new Font("Arial", 24));
        title.setTextFill(Color.BLACK);

        HBox avatarBox = new HBox(15);
        avatarBox.setAlignment(Pos.CENTER);

        Label selectAvatarLabel = new Label("Seleccionar un avatar");
        selectAvatarLabel.setFont(new Font("Arial", 18));
        selectAvatarLabel.setTextFill(Color.BLACK);

        List<ImageView> avatars = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            String imagePath = String.format("/images/avatar%d.jpg", i);
            ImageView avatar = new ImageView(new Image(getClass().getResource(imagePath).toExternalForm()));
            avatar.setFitWidth(100);
            avatar.setFitHeight(125);
            avatar.setOpacity(0.9);

            avatar.setOnMouseEntered(e -> applyHoverEffect(avatar));
            avatar.setOnMouseExited(e -> removeHoverEffect(avatar));

            final int index = i;
            avatar.setOnMouseClicked(e -> {
                AudioManager.getInstance().play("drawSword");
                for (ImageView av : avatars) {
                    av.setOpacity(0.4);
                    removeHoverEffect(av);
                }
                avatar.setOpacity(1.0);
                applyHoverEffect(avatar);

                String selectedAvatarStringPath = String.format("/images/avatar%d.jpg", index);
                if (playerNumber == 1) selectedAvatar1StringPath = selectedAvatarStringPath;
                else selectedAvatar2StringPath = selectedAvatarStringPath;
            });

            avatars.add(avatar);
        }

        avatarBox.getChildren().addAll(avatars);

        Label selectNameLabel = new Label("Elige tu alias ");
        selectNameLabel.setFont(new Font("Arial", 18));
        selectNameLabel.setTextFill(Color.BLACK);

        nameInput.setPromptText("Nombre del " + titleText);
        nameInput.setMaxWidth(200);
        nameInput.setStyle("-fx-font-size: 15px; -fx-background-radius: 18; -fx-padding: 10 16;");

        VBox box = new VBox(25, title, selectAvatarLabel, avatarBox, selectNameLabel, nameInput);
        box.setAlignment(Pos.CENTER);
        box.setStyle(
                "-fx-background-color: rgba(224, 224, 224, 0.8);" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-radius: 20;" +
                        "-fx-padding: 30;" +
                        "-fx-border-color: black;" +
                        "-fx-border-width: 2;"
        );
        return box;
    }

    private void applyHoverEffect(ImageView avatar) {
        avatar.setScaleX(1.2);
        avatar.setScaleY(1.2);
        avatar.setEffect(new DropShadow(20, Color.LIGHTSKYBLUE));
    }

    private void removeHoverEffect(ImageView avatar) {
        avatar.setScaleX(1.0);
        avatar.setScaleY(1.0);
        avatar.setEffect(null);
    }

    @Override
    protected void createControllers(Stage stage) {
        startButton.setOnAction(e -> {
            String playerOneName = playerOneInput.getText().trim();
            String playerTwoName = playerTwoInput.getText().trim();

            if (!playerOneName.isEmpty() && !playerTwoName.isEmpty() && selectedAvatar1StringPath != null && selectedAvatar2StringPath != null) {
                new StartGameController(stage, playerOneName, selectedAvatar1StringPath, playerTwoName, selectedAvatar2StringPath);
            } else {
                AudioManager.getInstance().play("error");
                new AlertController().showAlert("Por favor, complete todos los campos", Alert.AlertType.WARNING);
            }
        });
    }

    @Override
    protected void createStyles() {
    }
}
