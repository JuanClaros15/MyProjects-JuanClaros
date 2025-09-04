package edu.fiuba.algo3.model.Card.Special;

import edu.fiuba.algo3.controllers.SelectSectionController;
import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Section.PlayerField;
import edu.fiuba.algo3.model.Section.Section;
import edu.fiuba.algo3.model.SectionSelector;
import org.jetbrains.annotations.NotNull;

public class MoraleBoost extends Special {

    private static SectionSelector selector;

    public MoraleBoost(String name) {
        super(name);
    }

    public void applyInBoard(@NotNull Board board){




        for (PlayerField field : board.getAllPlayerFields()){
            if(field.isThePlayerField(owner)){
                field.applyMoraleBoostToSection(selector.select(board.getSections(owner)));
            }
        }
    }

    public static void setSelector(SectionSelector newSelector) {
        selector = newSelector;
    }


}