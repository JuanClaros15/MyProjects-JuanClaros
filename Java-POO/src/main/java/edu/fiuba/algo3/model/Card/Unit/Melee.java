package edu.fiuba.algo3.model.Card.Unit;

import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Modifier.Modifier;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.MeleeField;
import edu.fiuba.algo3.model.Section.PlayerField;
import edu.fiuba.algo3.model.Section.Section;

import java.util.List;

public class Melee extends Unit {


    public Melee(String name, int score, String type, Modifier modifier) {
        super(name, score, type, modifier);
    }



    @Override
    public void playIn(PlayerField playerField) {
        playerField.getMeleeSection().addCard(this);
    }


}

