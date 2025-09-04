package edu.fiuba.algo3.views.menu;

import edu.fiuba.algo3.views.audio.AudioManager;
import edu.fiuba.algo3.views.audio.VolumeControlView;
import edu.fiuba.algo3.views.general.TitleView;
import edu.fiuba.algo3.views.scenes.AddPlayersScene;
import edu.fiuba.algo3.views.scenes.GameScene;
import edu.fiuba.algo3.views.scenes.InfoScene;
import edu.fiuba.algo3.views.general.ButtonView;
import edu.fiuba.algo3.views.scenes.GeneralScene;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class MenuScene extends GeneralScene {
    HBox title;
    Button exitButton;
    Button playButton;
    Button rulesButton;
    HBox buttonContainer;
    VBox centerColumn;
    Region leftMargin;
    Region rightMargin;
    HBox mainHBox;
    VBox mainVBox;
    VolumeControlView volumeController;
    Pane root;

    public MenuScene(Stage stage) {
        super(stage);
    }

    @Override
    protected void createControllers(Stage stage) {
        playButton.setOnMouseClicked(e -> {
            AudioManager.getInstance().play("click");
            stage.setScene(new AddPlayersScene(stage).getScene());
        });

        exitButton.setOnMouseClicked(e ->{
            AudioManager.getInstance().play("click");
            stage.close();
        });

        rulesButton.setOnMouseClicked(e -> {
            AudioManager.getInstance().play("click");
            stage.setScene(new InfoScene(stage).getScene());
        });

    }

    @Override
    protected Pane createLayout() {
        root = new AnchorPane();

        volumeController = new VolumeControlView();
        title = new TitleView("Gwent - The Whitcher", 80);

        rulesButton = new ButtonView("Info");
        playButton = new ButtonView("Play");
        exitButton = new ButtonView("Exit");
        buttonContainer = new HBox(rulesButton, playButton, exitButton);

        centerColumn = new VBox(title, buttonContainer);

        leftMargin = new Region();
        rightMargin = new Region();
        mainHBox = new HBox(leftMargin, centerColumn, rightMargin);

        mainVBox = new VBox(mainHBox);

        root.getChildren().addAll(mainVBox, volumeController);

        return root;
    }

    @Override
    protected void createStyles() {
        AnchorPane.setTopAnchor(volumeController, 50.0);
        AnchorPane.setLeftAnchor(volumeController, 50.0);

        buttonContainer.setAlignment(Pos.CENTER);
        buttonContainer.setSpacing(50);

        centerColumn.setAlignment(Pos.CENTER);
        centerColumn.getChildren().addAll();
        centerColumn.prefHeightProperty().bind(root.heightProperty());
        centerColumn.setMaxWidth(600);
        centerColumn.setSpacing(100);

        mainHBox.prefWidthProperty().bind(root.widthProperty());
        mainVBox.prefHeightProperty().bind(root.heightProperty());

        HBox.setHgrow(leftMargin, Priority.ALWAYS);
        HBox.setHgrow(rightMargin, Priority.ALWAYS);

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.BLACK);
        shadow.setRadius(5);
        root.setEffect(shadow);
    }
}