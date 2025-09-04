package edu.fiuba.algo3.SecondSubmission;

import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Builders.GameBuilder;
import edu.fiuba.algo3.model.Card.Card;
import edu.fiuba.algo3.model.Card.Modifier.*;
import edu.fiuba.algo3.model.Card.Special.MoraleBoost;
import edu.fiuba.algo3.model.Card.Special.ScorchedEarth;
import edu.fiuba.algo3.model.Card.Special.Weather.ClearClimate;
import edu.fiuba.algo3.model.Card.Unit.Melee;
import edu.fiuba.algo3.model.Card.Unit.Range;
import edu.fiuba.algo3.model.Card.Unit.Siege;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.CardsContainer.Deck;
import edu.fiuba.algo3.model.CardsContainer.DiscardPile;
import edu.fiuba.algo3.model.CardsContainer.Hand;
import edu.fiuba.algo3.model.Game;
import edu.fiuba.algo3.model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class cardsWithModifiers {

    private Hand hand1;
    private Hand hand2;
    private Deck deck;
    private Player player1;
    private Player player2;
    private Board board;

    @BeforeEach
    void setUp() {

        Medic.setSelector(cards -> cards.get(0));
        Melee berserk = new Melee("Berserk", 4, "Melee",new Basic());
        Melee comandoRayas = new Melee("Comando de rayas azules", 3, "Melee", new Basic());


        deck = new Deck("Monsters");

        deck.addCard(berserk);
        deck.addCard(comandoRayas);



        hand1 = new Hand();
        hand2 = new Hand();
        player1 = new Player(deck, hand1, new DiscardPile(), "Franco");
        player2 = new Player(deck, hand2, new DiscardPile(), "Valentin");
        board = new Board(player1, player2);


        Melee arachas = new Melee("Arachas", 4, "Melee",new Basic());
        Melee prince = new Melee("Prince", 10, "Melee", new Basic());
        Siege trebuchet2 = new Siege("Trebuchet", 11, "Siege", new Bonded());
        Range albrich = new Range("Albrich", 5, "Range", new AddBaseValue());
        Melee geralt = new Melee("Geralt", 12, "Melee", new Spy());
        Range yennefer = new Range("Yennefer", 7, "Range", new Legend());


        hand1.addCard(arachas);
        hand1.addCard(prince);
        hand1.addCard(trebuchet2);
        hand1.addCard(geralt);
        hand1.addCard(yennefer);
        hand1.addCard(albrich);

        Siege ballista = new Siege("Ballista", 7, "Siege", new Basic());
        Range hawker = new Range("Hawker", 4, "Range", new AddBaseValue());
        Melee striga = new Melee("Striga", 8, "Melee", new Basic());
        Siege mangonel = new Siege("Mangonel", 9, "Siege", new Medic());
        Siege siegeTower = new Siege("Siege Tower", 10, "Siege", new Legend());
        Melee vesemir = new Melee("Vesemir", 6, "Melee", new Basic());


        hand2.addCard(ballista);
        hand2.addCard(striga);
        hand2.addCard(mangonel);
        hand2.addCard(hawker);
        hand2.addCard(vesemir);
        hand2.addCard(siegeTower);


    }


    @Test
    public void cardsWithModifiersTesting(){

        int initialHandSize = player1.getHand().getCards().size();

        for (int i = 0; i < initialHandSize; i++) {
            Card card = player1.playCard(player1.getHand().getCards().get(0), board);
            System.out.println("El jugador 1 jugó la carta: " + card.getName());
            System.out.println("Puntaje actual del jugador 1: " + board.getPlayerScore(player1).getValue());
        }



        for (int i = 0; i < player2.getHand().getCards().size(); i++) {
            Card card = player2.playCard(player2.getHand().getCards().get(0), board);
            System.out.println("El jugador 2 jugó la carta: " + card.getName());
            System.out.println("Puntaje actual del jugador 2: " + board.getPlayerScore(player2).getValue());
        }


        System.out.println("Puntaje final del jugador 1: " + board.getPlayerScore(player1).getValue());
        System.out.println("Puntaje final del jugador 2: " + board.getPlayerScore(player2).getValue());



    }

}
