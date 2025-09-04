package edu.fiuba.algo3.model.Card.Modifier;

import edu.fiuba.algo3.model.Card.Unit.Unit;

import java.util.List;

public interface AffectedByPassive {

    boolean isAffectedByPassive(Unit unit);
    void markAffectedByPassive(Unit unit);
    void resetAffectedUnits();
    boolean notifyApply();

}
