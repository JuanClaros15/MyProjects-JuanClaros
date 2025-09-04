package edu.fiuba.algo3.model.Card.Modifier;

import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.Section;

import java.util.List;

public abstract class Modifier {

    public abstract boolean isLegendary();
    public abstract boolean requiresAction();

    public abstract void applyPassive(Unit unit, List<Unit> unitCards);

    public abstract String getName();
    public abstract void applyActive(Unit unit, Board board, Player player);

}
