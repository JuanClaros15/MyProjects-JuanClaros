package edu.fiuba.algo3.model;

import edu.fiuba.algo3.model.Card.Unit.Unit;

import java.util.List;

public interface CardSelector {

    Unit select(List<Unit> cards);

}
