package edu.fiuba.algo3.model.Section;
import edu.fiuba.algo3.model.Card.Modifier.*;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.Score;
import edu.fiuba.algo3.model.Section.State.*;
import edu.fiuba.algo3.model.Section.State.SectionState;
import java.util.ArrayList;
import java.util.List;

public abstract class Section {

    private List<Unit> unitCards;
    private List<SectionState> states;
    private List<Modifier> activePassiveModifiers;


    public Section() {
        this.unitCards = new ArrayList<>();
        this.states = new ArrayList<>();
        this.activePassiveModifiers = new ArrayList<>();
    }

    public void addCard(Unit newUnit) {
        unitCards.add(newUnit);

        addPassiveModifiers(newUnit);

        for (Modifier modifier : activePassiveModifiers) {
            if(!(newUnit.haveLegendary())){
               applyCorrectPassive(modifier, newUnit);
            }
        }
    }


    private void applyCorrectPassive(Modifier modifier, Unit newUnit) {
        if (modifier instanceof AffectedByPassive){
           ((AffectedByPassive)modifier).resetAffectedUnits();
            modifier.applyPassive(newUnit, unitCards);
        }
        else {
            modifier.applyPassive(newUnit ,unitCards);}
    }



    private void addPassiveModifiers(Unit unit){
        Modifier modifier = unit.getModifier();
            if(!(modifier.requiresAction() && activePassiveModifiers.contains(modifier))) {
                activePassiveModifiers.add(modifier);
            }
    }


    public List<Unit> getUnits() {
        return unitCards;
    }

    public void addState(SectionState newState) {
        this.states.add(newState);
        newState.applyEffectToUnitCards(unitCards);
    }
    public void applyClimateEffect() { addState(new ClimateState()); }
    public void applyMoraleBoostEffect() {
        addState(new MoraleBoostState());
    }

    public void removeState(Class<? extends SectionState> stateClass) {
        states.removeIf(state -> state.getClass().equals(stateClass));
        if(states.isEmpty()) states.add(new NormalState());
        reapplyEffects();
    }
    private void reapplyEffects() {
        for(Unit unit : unitCards) {

            boolean affectedByPassive = false;

            for (Modifier modifier : activePassiveModifiers) {
                if (modifier instanceof AffectedByPassive) {
                    if (((AffectedByPassive)modifier).isAffectedByPassive(unit)) {
                        affectedByPassive = true;
                        break;
                    }
                }
            }

            if (!affectedByPassive) {
                unit.applyBasePoints();
            }

        }
        for(SectionState state : states) {
            if(!(state instanceof NormalState)){
                state.applyEffectToUnitCards(unitCards);
            }
        }
    }

    public Score getScore() {
        Score score = new Score(0);
        for (Unit unit : unitCards) {
            score = score.add(unit.getScore());
        }
        return score;
    }
    public int getPoinOfSection(){
        if(unitCards.isEmpty()) return 0;
        int poinOfSection = 0;
        for(Unit unit : unitCards) poinOfSection = (unit.getScore());
        return poinOfSection;
    }
    public Unit selecCardWhitPoint(int point){
        for (Unit unit : unitCards) {
            if(unit.getScore() == point){
                unitCards.remove(unit);
                return unit;
            }
        }
        return null;
    }
    public void clear(){
        unitCards.clear();
        states.clear();
        resetCardsWithModifiers();
        activePassiveModifiers.clear();
    }


    private void resetCardsWithModifiers(){
        for (Modifier modifier : activePassiveModifiers) {
            if (modifier instanceof AffectedByPassive) {
                ((AffectedByPassive) modifier).resetAffectedUnits();
            }
        }
    }




}
