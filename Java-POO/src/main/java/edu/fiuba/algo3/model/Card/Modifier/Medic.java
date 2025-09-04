package edu.fiuba.algo3.model.Card.Modifier;

import edu.fiuba.algo3.controllers.AlertController;
import edu.fiuba.algo3.controllers.MedicController;
import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Card.Unit.Unit;
import edu.fiuba.algo3.model.CardSelector;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.Section;
import javafx.scene.control.Alert;

import java.util.List;

public class Medic extends Modifier{

    private static CardSelector selector;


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

        List<Unit> unitRecoveredCards = player.getDiscardPile().getUnits();
        unitRecoveredCards.remove(unit);
        Unit revivedCard = selector.select(unitRecoveredCards);


        board.addCardToPlayerField(unit, player);
        if (revivedCard == null) {return;}
        player.getDiscardPile().removeSpecificCard(revivedCard);


        if (revivedCard.getModifier() instanceof Agile) {
            revivedCard.getModifier().applyActive(revivedCard, board, player);
        } else {
            board.addCardToPlayerField(revivedCard, player);
        }

    }


    @Override
    public String getName() {
        return "Medic";
    }
    public static void setSelector(CardSelector newSelector) {
        selector = newSelector;
    }

}
