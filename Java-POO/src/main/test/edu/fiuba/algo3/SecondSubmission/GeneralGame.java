package edu.fiuba.algo3.SecondSubmission;

import edu.fiuba.algo3.model.Builders.GameBuilder;
import edu.fiuba.algo3.model.Game;
import edu.fiuba.algo3.model.Score;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

public class GeneralGame {

    @Test
    public void testNamesAreSavedAndGetCorrectly() {

        String path = Paths.get("src/test/resources/json/example.json").toAbsolutePath().toString();
        GameBuilder builder = new GameBuilder(path);
        Game game = builder.buildGame("Juan", "mazo_jugador_uno", "Carlos", "mazo_jugador_dos");

        assert(game.getPlayer1().getName()).equals("Juan");

    }

}
