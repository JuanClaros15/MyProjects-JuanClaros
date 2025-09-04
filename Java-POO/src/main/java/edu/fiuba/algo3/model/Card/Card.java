package edu.fiuba.algo3.model.Card;

import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Special.Special;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Score;
import edu.fiuba.algo3.model.Section.Section;

public abstract class Card {
    private String name;

    public Card(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isSpecial() {
        return this instanceof Special;
    }

   public abstract void play(Board board, Player player);

}
