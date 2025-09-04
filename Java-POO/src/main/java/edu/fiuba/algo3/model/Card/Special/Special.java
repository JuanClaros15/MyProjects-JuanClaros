package edu.fiuba.algo3.model.Card.Special;


import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Card;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.Section;

public abstract class Special extends Card {
    protected Player owner;
    private String despcription;

    public Special(String name) {
        super(name);
    }

    public abstract void applyInBoard(Board board);
    public void addOwner(Player owner) { this.owner = owner;}

    public String getDespcription() { return despcription; }


    @Override
    public void play(Board board, Player player) {
        this.addOwner(player);

        applyInBoard(board);
    }


}
