package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.model.Builders.GameBuilder;
import edu.fiuba.algo3.model.Card.Modifier.Agile;
import edu.fiuba.algo3.model.Card.Modifier.Medic;
import edu.fiuba.algo3.model.Card.Special.MoraleBoost;
import edu.fiuba.algo3.model.Game;
import edu.fiuba.algo3.views.audio.AudioManager;
import edu.fiuba.algo3.views.scenes.ChangeTurnScene;
import edu.fiuba.algo3.views.scenes.GameScene;
import javafx.stage.Stage;

import java.nio.file.Paths;

public class StartGameController {

    private Game game;

    public StartGameController(Stage stage, String playerOneName, String selectedAvatar1StringPath, String playerTwoName, String selectedAvatar2StringPath){
        setGame(playerOneName, selectedAvatar1StringPath, playerTwoName, selectedAvatar2StringPath);
        stage.setScene(new ChangeTurnScene(stage, game).getScene());
    }

    public void setGame(String playerOneName, String selectedAvatar1StringPath, String playerTwoName, String selectedAvatar2StringPath) {
        AudioManager.getInstance().play("click");
        AudioManager.getInstance().playGameMusic();
        String path = Paths.get("src/test/resources/json/gwent.json").toAbsolutePath().toString();
        GameBuilder builder = new GameBuilder(path);
        Game game = builder.buildGame(playerOneName, "mazo_jugador_uno", playerTwoName, "mazo_jugador_dos");
        this.game = game;
        game.getPlayer1().setAvatarImageStringPath(selectedAvatar1StringPath);
        game.getPlayer2().setAvatarImageStringPath(selectedAvatar2StringPath);
        game.startNewRound();

        Medic.setSelector(new MedicController());

        Agile.setSelector(sections -> {
            SelectSectionController controller = new SelectSectionController();
            return controller.select(sections);
        });

        MoraleBoost.setSelector(sections -> {
            SelectSectionController controller = new SelectSectionController();
            return controller.select(sections);
        });

    }
}
