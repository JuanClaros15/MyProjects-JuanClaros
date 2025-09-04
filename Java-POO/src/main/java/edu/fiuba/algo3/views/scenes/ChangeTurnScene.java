package edu.fiuba.algo3.views.scenes;

import edu.fiuba.algo3.model.Game;
import edu.fiuba.algo3.views.audio.AudioManager;
import edu.fiuba.algo3.views.general.ButtonView;
import edu.fiuba.algo3.views.general.TitleView;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Random;

public class ChangeTurnScene {

    private ButtonView continueButton;
    private TitleView titleTurns;
    private Game game;
    protected Pane root;
    private Scene scene;

    public ChangeTurnScene(Stage stage, Game game) {
        this.game = game;
        root = createLayout();
        createControllers(stage);
        createStyles();
        loadBackgroundImage(root);

        Scene oldScene = stage.getScene();
        if (oldScene != null) {
            scene = new Scene(root, stage.getScene().getWidth(), stage.getScene().getHeight());
        } else {
            scene = new Scene(root);
        }
    }

    protected Pane createLayout() {
        game.getCurrentRound().nextTurn();
        titleTurns = new TitleView("Turno de " + game.getCurrentRound().getCurrentPlayer().getName(), 50);
        continueButton = new ButtonView("Continuar");

        VBox layout = new VBox(40, titleTurns, continueButton);
        layout.setAlignment(Pos.CENTER);

        return layout;
    }

    protected void createControllers(Stage stage) {
        continueButton.setOnAction(e -> {
            AudioManager.getInstance().play("click");
            stage.setScene(new GameScene(stage, game).getScene());
        });
    }

    protected void createStyles() {
    }

    private void loadBackgroundImage(Pane root) {
        Random random = new Random();
        int number = random.nextInt(5) + 1;
        String imagePath = String.format("/images/shiftTurn%d.jpg", number);
        Image image = new Image(getClass().getResource(imagePath).toExternalForm());
        BackgroundImage backgroundImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
        root.setBackground(new Background(backgroundImage));
    }

    public Scene getScene() {
        return scene;
    }
}
