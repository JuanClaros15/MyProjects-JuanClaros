package edu.fiuba.algo3.views.scenes;

import edu.fiuba.algo3.model.Game;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.views.audio.AudioManager;
import edu.fiuba.algo3.views.general.ButtonView;
import edu.fiuba.algo3.views.general.TitleView;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ChangeRoundScene {
    private ButtonView continueButton;
    private TitleView titleTurns;
    private TitleView titleStart;
    private Game game;
    protected Pane root;
    private Scene scene;
    private Player roundWinner;

    public ChangeRoundScene(Stage stage, Game game, Player roundWinner) {
        this.game = game;
        this.roundWinner = roundWinner;
        root = createLayout();
        createControllers(stage);
        createStyles();
        loadBackgroundImage(root);

        Scene oldSecene = stage.getScene();
        if(oldSecene != null) {
            scene = new Scene(root, stage.getWidth(), stage.getHeight());
        } else {
            scene = new Scene(root);
        }
    }
    protected Pane createLayout() {

        if(roundWinner == null) {
            titleTurns = new TitleView("Ronda empatada" , 50);
        }
        else{
            titleTurns = new TitleView("Ganador de la ronda es " + roundWinner.getName(), 50);
        }

        titleStart = new TitleView("Empieza la ronda " + game.getRoundNumber(), 50);
        continueButton = new ButtonView("Continuar");

        VBox layout = new VBox(40, titleTurns,titleStart, continueButton);
        layout.setAlignment(Pos.CENTER);

        return layout;
    }

    protected void createControllers(Stage stage) {
        continueButton.setOnAction(e -> {
            AudioManager.getInstance().play("click");
            stage.setScene(new GameScene(stage, game).getScene());
        });
    }

    private void loadBackgroundImage(Pane root) {
        Image image = new Image(getClass().getResource("/images/ChangeRound.jpg").toExternalForm());
        BackgroundImage backgroundImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
        root.setBackground(new Background(backgroundImage));
    }

    protected void createStyles() {}
    public Scene getScene() {
        return scene;
    }
}
