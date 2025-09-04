package edu.fiuba.algo3.SecondSubmission;

import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Modifier.AddBaseValue;
import edu.fiuba.algo3.model.Card.Modifier.Agile;
import edu.fiuba.algo3.model.Card.Modifier.Basic;
import edu.fiuba.algo3.model.Card.Modifier.Medic;
import edu.fiuba.algo3.model.Card.Unit.Melee;
import edu.fiuba.algo3.model.CardsContainer.Deck;
import edu.fiuba.algo3.model.CardsContainer.DiscardPile;
import edu.fiuba.algo3.model.CardsContainer.Hand;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Score;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UsingMedicCard {

    private Hand hand1;
    private Hand hand2;
    private Deck deck;
    private Player player1;
    private Player player2;
    private Board board;

    @BeforeEach
    void setUp() {

        deck = new Deck("Monsters");
        hand1 = new Hand();
        hand2 = new Hand();
        player1 = new Player(deck, hand1, new DiscardPile(), "Franco");
        player2 = new Player(deck, hand2, new DiscardPile(), "Valentin");
        board = new Board(player1, player2);
        Medic.setSelector(cards -> cards.get(0));

    }


    @Test
    public void obtainCardUsingAMedicCard() {

        Melee arachas = new Melee("Arachas", 4, "Melee", new Basic());
        Melee prince = new Melee("Prince", 10, "Melee", new Medic());

        hand1.addCard(arachas);
        hand1.addCard(prince);

        player1.playCard(arachas, board);
        player1.playCard(prince, board);


        Score finalScore = board.getPlayerScore(player1);
        assert(new Score(18).equals(finalScore));



    }



}
