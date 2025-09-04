package edu.fiuba.algo3.model.Card.Modifier;

import edu.fiuba.algo3.controllers.AlertController;
import edu.fiuba.algo3.controllers.ModifierController;
import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.Section;
import javafx.scene.control.Alert;

import java.util.ArrayList;
import java.util.List;

public class AddBaseValue extends Modifier implements AffectedByPassive {


    private Boolean firstApplied = false;
    private List<Unit> affectedUnits = new ArrayList<>();

    @Override
    public boolean requiresAction() {
        return false;
    }

    @Override
    public void applyPassive(Unit unit, List<Unit> unitCards) {
        for(Unit u : unitCards){

                if(!isAffectedByPassive(u)){
                    u.addScore(1);
                    markAffectedByPassive(u);
                }
        }

        if(!firstApplied){
            firstApplied = true;
        }
    }

    @Override
    public void applyActive(Unit unit, Board board, Player player) { }

    @Override
    public String getName() {
        return "Add Value";
    }


    @Override
    public boolean isLegendary() {
        return false;
    }

    @Override
    public boolean isAffectedByPassive(Unit unit) {
        return affectedUnits.contains(unit);
    }

    @Override
    public void markAffectedByPassive(Unit unit) {
        affectedUnits.add(unit);
    }

    @Override
    public void resetAffectedUnits() {
        affectedUnits.clear();
        firstApplied = false;
    }

    @Override
    public boolean notifyApply() {
        return firstApplied;
    }



    public void removeAffectedUnit(Unit unit) {
        affectedUnits.remove(unit);
    }


}
