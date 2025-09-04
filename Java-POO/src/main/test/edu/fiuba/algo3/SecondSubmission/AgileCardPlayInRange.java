package edu.fiuba.algo3.SecondSubmission;

import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Modifier.Agile;
import edu.fiuba.algo3.model.Card.Modifier.Basic;
import edu.fiuba.algo3.model.Card.Special.MoraleBoost;
import edu.fiuba.algo3.model.Card.Unit.Melee;
import edu.fiuba.algo3.model.Card.Unit.Siege;
import edu.fiuba.algo3.model.CardsContainer.Deck;
import edu.fiuba.algo3.model.CardsContainer.DiscardPile;
import edu.fiuba.algo3.model.CardsContainer.Hand;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Score;
import edu.fiuba.algo3.model.Section.RangeField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AgileCardPlayInRange {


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
        Agile.setSelector(sections -> sections.get(1));
    }


    @Test
    public void testAgileCard() {
        Melee arachas = new Melee("Arachas", 4, "Melee", new Agile());

        hand1.addCard(arachas);

        player1.playCard(arachas, board);

        assertEquals(4, board.getPlayerField(player1).getRangeSection().getPoinOfSection());
    }



}
