package edu.fiuba.algo3.model.Card.Unit;

import edu.fiuba.algo3.model.Card.Modifier.Modifier;
import edu.fiuba.algo3.model.Score;
import edu.fiuba.algo3.model.Section.MeleeField;
import edu.fiuba.algo3.model.Section.PlayerField;
import edu.fiuba.algo3.model.Section.RangeField;
import edu.fiuba.algo3.model.Section.SiegeField;

import java.util.List;

public class Siege extends Unit {

    public Siege(String name, int score, String type, Modifier modifier) {
        super(name, score, type, modifier);
    }


    @Override
    public void playIn(PlayerField playerField) {
        playerField.getSiegeSection().addCard(this);
    }
}
