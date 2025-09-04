package edu.fiuba.algo3.views.scenes;

import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.views.general.ButtonView;
import edu.fiuba.algo3.views.general.TitleView;
import edu.fiuba.algo3.views.menu.MenuScene;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Random;

public class EndGameScene {

    private ButtonView continueButton;
    private TitleView titleWinner;
    private Player winner;
    protected Pane root;
    private Scene scene;

    public EndGameScene(Stage stage, Player winner) {
        this.winner = winner;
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

        if(winner == null){
            titleWinner = new TitleView( "Empatan ambos jugadores", 50);
        }else{
            titleWinner = new TitleView("!!! " + winner.getName() + " wins the game! =) !!!!", 50);
        }
        continueButton = new ButtonView("Back to Menu");
        VBox layout = new VBox(40, titleWinner, continueButton);
        layout.setAlignment(Pos.CENTER);

        return layout;
    }

    protected void createControllers(Stage stage) {
        continueButton.setOnAction(e -> stage.setScene(new MenuScene(stage).getScene()));
    }

    protected void createStyles() {
        // Podés agregar estilos si querés más adelante
    }

    private void loadBackgroundImage(Pane root) {
        Random random = new Random();
        int number = random.nextInt(5) + 1;
        String imagePath = String.format("/images/shiftTurn%d.jpg", number);
        Image image = new Image(getClass().getResource(imagePath).toExternalForm());
        BackgroundImage backgroundImage = new BackgroundImage(
                image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT
        );
        root.setBackground(new Background(backgroundImage));
    }

    public Scene getScene() {
        return scene;
    }
}
