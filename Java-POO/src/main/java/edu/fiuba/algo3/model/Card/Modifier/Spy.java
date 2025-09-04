package edu.fiuba.algo3.model.Card.Modifier;

import edu.fiuba.algo3.controllers.ModifierController;
import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.PlayerField;
import edu.fiuba.algo3.model.Section.Section;

import java.util.List;

public class Spy extends Modifier{


    @Override
    public boolean isLegendary() {
        return false;
    }

    @Override
    public boolean requiresAction() {
        return true;
    }

    @Override
    public void applyPassive(Unit unit, List<Unit> unitCards) {

    }

    @Override
    public void applyActive(Unit unit, Board board, Player player) {

        PlayerField opponentField = board.getOponentField(player);
        opponentField.addCardInSection(unit);

        for (int i = 0; i < 2; i++) { player.drawCard();}

    }

    @Override
    public String getName() {
        return "Spy";
    }


}
