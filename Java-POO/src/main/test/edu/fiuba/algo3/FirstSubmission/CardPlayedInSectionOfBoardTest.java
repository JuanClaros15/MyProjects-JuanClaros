package edu.fiuba.algo3.FirstSubmission;

import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Modifier.Basic;
import edu.fiuba.algo3.model.Card.Unit.*;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.CardsContainer.*;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.Section;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class CardPlayedInSectionOfBoardTest {

    private Player player1;
    private Player player2;
    private Melee meleeCard;
    private Range rangeCard;
    private Siege siegeCard;
    private Board board;

    @BeforeEach
    void setUp() {
        meleeCard = new Melee("Warrior", 5, "melee", new Basic());
        rangeCard = new Range("Ranger", 4, "range", new Basic());
        siegeCard = new Siege("Siege", 3, "siege", new Basic());
        Deck deck = new Deck("Monsters");
        deck.addCard(meleeCard);

        Hand hand = new Hand();
        DiscardPile discardPile = new DiscardPile();

        player1 = new Player(deck, hand, discardPile, "Nahuel");
        player2 = new Player(new Deck("Nilfgaard"), new Hand(), new DiscardPile(), "Bot");
        board = new Board(player1, player2);

        player1.drawCard();
    }


    @Test
    public void testPlayerCanPlaceMeleeUnitCardInCorrectSection() {

        player1.playCard(meleeCard, board);
        Section meleeSection = board.getPlayerField(player1).getMeleeSection();

        assertEquals(5, meleeSection.getScore().getValue());
    }

    @Test
    public void testPlayerCanPlaceRangeUnitCardInCorrectSection() {

        player1.playCard(rangeCard, board);
        Section rangeSection = board.getPlayerField(player1).getRangeSection();

        assertEquals(4, rangeSection.getScore().getValue());
    }

    @Test
    public void testPlayerCanPlaceSiegeUnitCardInCorrectSection() {

        player1.playCard(siegeCard, board);
        Section siegeSection = board.getPlayerField(player1).getSiegeSection();

        assertEquals(3, siegeSection.getScore().getValue());
    }
}
