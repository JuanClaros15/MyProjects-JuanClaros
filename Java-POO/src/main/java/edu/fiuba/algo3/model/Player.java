package edu.fiuba.algo3.model;

import edu.fiuba.algo3.model.Card.Card;
import edu.fiuba.algo3.model.Card.Modifier.Modifier;
import edu.fiuba.algo3.model.Card.Special.MoraleBoost;
import edu.fiuba.algo3.model.Card.Special.Special;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.CardsContainer.DiscardPile;
import edu.fiuba.algo3.model.CardsContainer.Hand;
import edu.fiuba.algo3.model.CardsContainer.Deck;
import edu.fiuba.algo3.model.Section.Section;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private Deck deck;
    private Hand hand;
    private DiscardPile discardPile;
    private String name;
    private int roundsWon = 0;
    private boolean hasPass = false;
    private int lifes = 2;
    private boolean initialRound = true;
    private String avatarImageStringPath;

    public Player(Deck deck, Hand hand, DiscardPile discardPile, String name) {
        this.deck = deck;
        this.hand = hand;
        this.discardPile = discardPile;
        this.name = name;
    }

    // PLAYER ACTIONS
    public void drawCard() {
        Card card = deck.draw();
        if (card != null) {
            hand.addCard(card);
        }
    }

    public void replaceCards(@NotNull List<Card> cardsToReplace) {
        List<Card> copia = new ArrayList<>(cardsToReplace);

        for (Card card : copia) {
            if (hand.removeSpecificCard(card)) {
                deck.addCard(card);
            }
        }

        for (int i = 0; i < copia.size(); i++) {
            Card newCard = deck.draw();
            if (newCard != null) {
                hand.addCard(newCard);
            }
        }
    }

    public Card playCard(Card playedCard, Board board) {
        if(this.hasPass) return null;

        addToDiscardPile(playedCard);
        playedCard.play(board, this);
        this.hand.removeCard(playedCard);
        return playedCard;
    }

    public void passTurn(){
        this.hasPass = true;
    }

    public void resetTurn(){
        this.hasPass = false;
    }

    public void addToDiscardPile(Card card) {
        this.discardPile.addCard(card);
    }

    public DiscardPile getDiscardPile() {
        return discardPile;
    }

    public Deck getDeck() {
        return deck;
    }

    public Hand getHand() {
        return hand;
    }

    public String getName() {
        return name;
    }

    public int getRoundsWon() {
        return roundsWon;
    }

    public void winRound() {
        roundsWon++;
    }

    public void loseRound() {
        lifes--;
    }

    public boolean hasPass() {
        return hasPass;
    }

    public int getLifes() {
        return lifes;
    }

    public Unit selectedUnitFromDiscardPile(List<Unit> discardUnits) {
        return discardUnits.get(0);
    }

    public void endInitialRound(){
        initialRound = false;
    }

    public boolean getInitialRound() {
        return initialRound;
    }

    public void setAvatarImageStringPath(String avatarImageStringPath) {
        this.avatarImageStringPath = avatarImageStringPath;
    }

    public String getAvatarImageStringPath() {
        return avatarImageStringPath;
    }

}