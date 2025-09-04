package edu.fiuba.algo3.model.CardsContainer;

import edu.fiuba.algo3.model.Card.Card;
import edu.fiuba.algo3.model.Card.Unit.Unit;

import java.util.ArrayList;
import java.util.List;

public class DiscardPile extends CardsContainer {
    public void resetDiscardPile(Hand hand) {
        List<Card> cards = this.getCards();
        while (!cards.isEmpty()) {
            Card card = cards.remove(0);
            hand.addCard(card);
        }
    }


    public List<Unit> getUnits() {
        List<Unit> units = new ArrayList<>();
        for (Card card : this.getCards()) {
            if (card instanceof Unit) {
                ((Unit) card).applyBasePoints();
                units.add((Unit) card);
            }
        }
        return units;
    }

}
