package edu.fiuba.algo3.model.Card.Modifier;

import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.Section;

import java.util.List;

public class Legend extends Modifier{

    @Override
    public boolean requiresAction() {
        return false;
    }

    @Override
    public void applyPassive(Unit unit, List<Unit> unitCards) {

    }

    @Override
    public void applyActive(Unit unit, Board board, Player player) {

    }

    @Override
    public String getName() {
        return "Legend";
    }

    @Override
    public boolean isLegendary() {
        return true;
    }
}
