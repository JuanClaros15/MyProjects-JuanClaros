package edu.fiuba.algo3.views.scenes;
import edu.fiuba.algo3.controllers.ChangeHandController;
import edu.fiuba.algo3.controllers.EndTurnController;
import edu.fiuba.algo3.controllers.PlayCardController;
import edu.fiuba.algo3.model.Game;
import edu.fiuba.algo3.views.cards.HandView;
import edu.fiuba.algo3.views.general.ButtonView;
import edu.fiuba.algo3.views.gameViews.PlayerView;
import edu.fiuba.algo3.views.gameViews.BoardView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class GameScene {

    private BorderPane layoutPrincipal;
    private PlayerView player1view;
    private PlayerView player2view;
    private BoardView boardView;
    private ButtonView exitButton;
    private ButtonView useCardButton;
    private ButtonView endTurnButton;
    private ButtonView changeHandButton;
    private Game game;
    protected Pane root;
    private Scene scene;
    private HandView handView;
    private VBox rightPane;
    private VBox leftPane;
    private VBox centerPane;

    public GameScene(Stage stage, Game game) {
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
        layoutPrincipal = new BorderPane();
        player1view = new PlayerView(game.getPlayer1(), game);
        player2view = new PlayerView(game.getPlayer2(), game);
        boardView = new BoardView(game.getBoard(), game.getCurrentRound().getCurrentPlayer(), game.getCurrentRound().getOponentPlayer());
        handView = new HandView(game.getCurrentRound().getCurrentPlayer().getHand());
        useCardButton = new ButtonView(" Usar la Carta ");
        endTurnButton = new ButtonView("Terminar Turno");
        changeHandButton = new ButtonView("Cambiar Mano");
        exitButton = new ButtonView("X");

        Region spacer1 = new Region();
        leftPane = new VBox(player1view, spacer1, endTurnButton);
        VBox.setVgrow(spacer1, Priority.ALWAYS);
        leftPane.setAlignment(Pos.CENTER);
        leftPane.setPadding(new Insets(20));

        centerPane = new VBox(30, boardView, handView);
        centerPane.setAlignment(Pos.CENTER);
        VBox.setVgrow(boardView, Priority.ALWAYS);

        Region spacer2 = new Region();
        if (game.getCurrentRound().getCurrentPlayer().getInitialRound()){
            rightPane = new VBox(15, player2view, spacer2, changeHandButton, useCardButton);
        }else {
            rightPane = new VBox(player2view, spacer2, useCardButton);
        };
        VBox.setVgrow(spacer2, Priority.ALWAYS);
        rightPane.setAlignment(Pos.TOP_CENTER);
        rightPane.setPadding(new Insets(20));

        layoutPrincipal.setLeft(leftPane);
        layoutPrincipal.setCenter(centerPane);
        layoutPrincipal.setRight(rightPane);

        StackPane centerWrapper = new StackPane(layoutPrincipal);
        centerWrapper.setAlignment(Pos.CENTER);

        VBox finalLayout = new VBox(layoutPrincipal);
        VBox.setVgrow(layoutPrincipal, Priority.ALWAYS);

        AnchorPane root = new AnchorPane(finalLayout, exitButton);
        AnchorPane.setTopAnchor(exitButton, 10.0);
        AnchorPane.setRightAnchor(exitButton, 10.0);
        AnchorPane.setTopAnchor(finalLayout, 50.0);
        AnchorPane.setLeftAnchor(finalLayout, 50.0);
        AnchorPane.setBottomAnchor(finalLayout, 20.0);
        AnchorPane.setRightAnchor(finalLayout, 50.0);

        return root;
    }

    protected void createStyles() {
        handView.setStyle("-fx-background-color: rgba(0,0,0,0.05); -fx-padding: 20;");
    }

    protected void createControllers(Stage stage) {
        exitButton.setOnAction(e -> stage.close());
        useCardButton.setOnAction(e -> new PlayCardController(handView.getSelectedCard(), game, stage, boardView));
        changeHandButton.setOnAction(e -> new ChangeHandController(game, stage));
        endTurnButton.setOnAction(e -> new EndTurnController(game, stage));
    }

    private void loadBackgroundImage(Pane root) {
        Image image = new Image(getClass().getResource("/images/GwentWidescreen4k.jpg").toExternalForm());
        BackgroundImage backgroundImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
        root.setBackground(new Background(backgroundImage));
    }

    public Scene getScene() {
        return scene;
    }
}
