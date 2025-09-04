package edu.fiuba.algo3.ThirdSubmission;


import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Builders.GameBuilder;
import edu.fiuba.algo3.model.Card.Card;
import edu.fiuba.algo3.model.Card.Special.MoraleBoost;
import edu.fiuba.algo3.model.Card.Special.Special;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.Game;
import edu.fiuba.algo3.model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class LoggerWithJson {
    private static final Logger logger = Logger.getLogger("GameLogger");
    private Game game;
    private Player player1;
    private Player player2;
    private Board board;

    @BeforeEach
    public void setUp() {
        String absolutePath = Paths.get("src/test/resources/json/example.json").toAbsolutePath().toString();
        GameBuilder builder = new GameBuilder(absolutePath);
        this.game = builder.buildGame("Alex", "mazo_jugador_uno", "Felix", "mazo_jugador_dos");
        player1 = game.getPlayer1();
        player2 = game.getPlayer2();
        board = game.getBoard();
        MoraleBoost.setSelector(sections -> sections.get(0));
    }

    @Test
    public void testSimulatedGameLogging() {
        while (!game.gameOver()) {
            game.startNewRound();

            Map<Player, Integer> cardsPlayedThisRound = new HashMap<>();
            cardsPlayedThisRound.put(player1, 0);
            cardsPlayedThisRound.put(player2, 0);

            while (!game.getCurrentRound().isOver()) {
                Player current = game.getCurrentRound().getCurrentPlayer();
                int playedCount = cardsPlayedThisRound.get(current);

                if (playedCount < 3 && !current.getHand().getCards().isEmpty()) {
                    Card currentCard = current.playCard(current.getHand().getCards().get(0), board);
                    cardsPlayedThisRound.put(current, playedCount + 1);

                    if (currentCard instanceof Unit) {
                        Unit unit = (Unit) currentCard;
                        logger.info(current.getName() + " jugó una carta de UNIDAD: " + unit.getName()
                                + " con " + unit.getScore()+ " puntos, puntaje total: "
                                + board.getPlayerScore(current).getValue());
                    } else if (currentCard instanceof Special) {
                        logger.info(current.getName() + " jugó una carta ESPECIAL: " + currentCard.getName()
                                + ", puntaje total: " + board.getPlayerScore(current).getValue());
                    } else {
                        logger.info(current.getName() + " jugó una carta desconocida: " + currentCard.getName());
                    }
                } else {
                    current.passTurn();
                    logger.info(current.getName() + " pasó su turno");
                }
                game.getCurrentRound().nextTurn();
            }
            int puntosPlayer1 = board.getPlayerScore(player1).getValue();
            int puntosPlayer2 = board.getPlayerScore(player2).getValue();
            game.getCurrentRound().roundWinner();
            logger.info("Puntaje final de la ronda: "
                    + player1.getName() + " = " + puntosPlayer1 + ", "
                    + player2.getName() + " = " + puntosPlayer2);
            logger.info("Fin de la ronda. "
                    + player1.getName() + " ganó " + player1.getRoundsWon() + " rondas, "
                    + player2.getName() + " ganó " + player2.getRoundsWon() + " rondas");
        }

        // empate o ganador
        if(game.getWinner() == null){
            logger.info("Fin da la partida, ambos jugadores empataron");
        }else{
            logger.info("El ganador de la partida es: " + game.getWinner().getName());
        }
    }
}
