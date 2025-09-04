package edu.fiuba.algo3.ThirdSubmission;

import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Card;
import edu.fiuba.algo3.model.Card.Modifier.*;
import edu.fiuba.algo3.model.Card.Special.MoraleBoost;
import edu.fiuba.algo3.model.Card.Special.Special;
import edu.fiuba.algo3.model.Card.Special.Weather.ClearClimate;
import edu.fiuba.algo3.model.Card.Special.Weather.Climate;
import edu.fiuba.algo3.model.Card.Unit.*;
import edu.fiuba.algo3.model.CardsContainer.*;
import edu.fiuba.algo3.model.Game;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.*;
import edu.fiuba.algo3.model.Section.Section;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class GameLoggerTest {

    private static final Logger logger = Logger.getLogger("GameLogger");
    private Hand hand1;
    private Hand hand2;
    private Deck deck1;
    private Deck deck2;
    private DiscardPile discardPile1;
    private DiscardPile discardPile2;
    private Player player1;
    private Player player2;
    private Board board;
    List<Class<? extends Section>> secciones;

    @BeforeEach
    void setUp() {

        deck1 = new Deck("Monsters");
        deck2 = new Deck("Nilfgaard");
        hand1 = new Hand();
        hand2 = new Hand();
        discardPile1 = new DiscardPile();
        discardPile2 = new DiscardPile();
        player1 = new Player(deck1, hand1, discardPile1, "Franco");
        player2 = new Player(deck2, hand2, discardPile2, "Valentín");
        board = new Board(player1, player2);
        secciones = new ArrayList<>();
        secciones.add(MeleeField.class);
        MoraleBoost.setSelector(sections -> sections.get(0));
    }

    @Test
    public void testSimulatedGameLogging() {
        Melee arachas = new Melee("Arachas", 4, "Melee",new Basic());
        Melee prince = new Melee("Prince", 10, "Melee", new Basic());
        Siege cyclops = new Siege("Cyclops", 11, "Siege", new Basic());
        Range albrich = new Range("Albrich", 5, "Range", new Basic());
        Melee geralt = new Melee("Geralt", 12, "Melee", new Basic());
        Range yennefer = new Range("Yennefer", 7, "Range", new Basic());
        Siege trebuchet = new Siege("Trebuchet", 6, "Siege", new Basic());
        Range triss = new Range("Triss", 8, "Range", new Basic());
        ClearClimate sunday = new ClearClimate("Sunday");
        MoraleBoost boost = new MoraleBoost("Boost");

        Siege ballista = new Siege("Ballista", 7, "Siege", new Basic());
        Range hawker = new Range("Hawker", 4, "Range", new Basic());
        Melee striga = new Melee("Striga", 8, "Melee", new Basic());
        Siege mangonel = new Siege("Mangonel", 9, "Siege", new Basic());
        Siege siegeTower = new Siege("Siege Tower", 10, "Siege", new Basic());
        Melee vesemir = new Melee("Vesemir", 6, "Melee", new Basic());
        Range cahir = new Range("Cahir", 9, "Range", new Basic());
        Melee roach = new Melee("Roach", 3, "Melee", new Basic());
        Climate snow = new Climate("Snow", secciones);
        MoraleBoost boost2 = new MoraleBoost("Boost");

        hand1.addCard(arachas);
        hand1.addCard(prince);
        hand1.addCard(cyclops);
        hand1.addCard(albrich);
        hand1.addCard(boost);
        hand1.addCard(geralt);
        hand1.addCard(yennefer);
        hand1.addCard(trebuchet);
        hand1.addCard(triss);
        hand1.addCard(sunday);

        hand2.addCard(hawker);
        hand2.addCard(ballista);
        hand2.addCard(striga);
        hand2.addCard(mangonel);
        hand2.addCard(siegeTower);
        hand2.addCard(snow);
        hand2.addCard(vesemir);
        hand2.addCard(cahir);
        hand2.addCard(roach);
        hand2.addCard(boost2);

        Game game = new Game(player1, player2, board);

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

        //empate o ganador
        if(game.getWinner() == null){
            logger.info("Fin da la partida, ambos jugadores empataron");
        }else{
            logger.info("El ganador de la partida es: " + game.getWinner().getName());
        }
    }
}
