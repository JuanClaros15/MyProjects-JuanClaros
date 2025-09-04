package edu.fiuba.algo3.model.Card.Modifier;

import edu.fiuba.algo3.controllers.SelectSectionController;
import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.Section;
import edu.fiuba.algo3.model.SectionSelector;

import java.util.List;

public class Agile extends Modifier{

    private static SectionSelector selector;


    public static void setSelector(SectionSelector newSelector) {
        selector = newSelector;
    }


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

        List<Section> agileSections = List.of(board.getPlayerField(player).getMeleeSection(),
                                              board.getPlayerField(player).getRangeSection());

        Section selectedSection = selector.select(agileSections);

        selectedSection.addCard(unit);
    }

    @Override
    public String getName() {
        return "Agile";
    }


}
