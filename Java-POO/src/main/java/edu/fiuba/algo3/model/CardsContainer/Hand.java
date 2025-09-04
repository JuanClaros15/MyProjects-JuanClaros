package edu.fiuba.algo3.model.CardsContainer;

import edu.fiuba.algo3.model.Card.Card;


public class Hand extends CardsContainer {

    public void removeCard(Card card) {
        cards.remove(card);
    }
}
