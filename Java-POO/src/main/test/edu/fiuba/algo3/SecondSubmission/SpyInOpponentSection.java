package edu.fiuba.algo3.SecondSubmission;


import edu.fiuba.algo3.model.*;
import edu.fiuba.algo3.model.Builders.GameBuilder;
import edu.fiuba.algo3.model.Card.Modifier.AddBaseValue;
import edu.fiuba.algo3.model.Card.Modifier.Basic;
import edu.fiuba.algo3.model.Card.Modifier.Spy;
import edu.fiuba.algo3.model.Card.Special.MoraleBoost;
import edu.fiuba.algo3.model.Card.Unit.Melee;
import edu.fiuba.algo3.model.Card.Unit.Range;
import edu.fiuba.algo3.model.Card.Unit.Siege;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.CardsContainer.DiscardPile;
import edu.fiuba.algo3.model.CardsContainer.Hand;
import edu.fiuba.algo3.model.CardsContainer.Deck;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class SpyInOpponentSection {

    private Hand hand1;
    private Hand hand2;
    private Player player1;
    private Player player2;
    private Board board;
    private Deck deckPlayer;


    @BeforeEach
    void setUp() {

        hand1 = new Hand();
        hand2 = new Hand();


        deckPlayer = new Deck("Monsters");


        player1 = new Player(deckPlayer, hand1, new DiscardPile(), "Franco");
        player2 = new Player(deckPlayer, hand2, new DiscardPile(), "Valentin");
        board = new Board(player1, player2);

    }


    @Test
    public void spyCardInOpponentSection(){

        Melee arachas = new Melee("Arachas", 4, "Melee", new Basic());
        Melee prince = new Melee("Prince", 10, "Melee", new Basic());
        Siege cyclops = new Siege("Cyclops", 11, "Siege", new Basic());
        Range archer = new Range("archer", 5, "range", new Basic());

        Siege trebuchet = new Siege("trebuchet long distance", 8, "catapult", new Spy());


        deckPlayer.addCard(arachas);
        deckPlayer.addCard(prince);


        hand1.addCard(cyclops);
        hand1.addCard(trebuchet);
        hand2.addCard(archer);


        player1.playCard(cyclops, board);
        player2.playCard(archer, board);

        System.out.println("El jugador 1 jugo cyclops, actualmente su score es: " + board.getPlayerScore(player1).getValue());
        System.out.println("El jugador 2 jugo archer, actualmente su score es: " + board.getPlayerScore(player2).getValue());


        player1.playCard(trebuchet, board); // play spy card

        System.out.println("El jugador1 jugo una carta con modificador espia");


        Score scorePlayer1 = board.getPlayerScore(player1);
        Score scorePlayer2 = board.getPlayerScore(player2);

        assertTrue(new Score(11).equals(scorePlayer1), new String("el score del jugador 1 al finalizar deberia ser " + scorePlayer1.getValue()));
        assertTrue(new Score(13).equals(scorePlayer2), new String("el score del jugador 2 al finalizar deberia ser " + scorePlayer2.getValue()));


        System.out.println("jugador 1 score final es: " + board.getPlayerScore(player1).getValue());
        System.out.println("jugador 2 score final es: " + board.getPlayerScore(player2).getValue());





    }







}
