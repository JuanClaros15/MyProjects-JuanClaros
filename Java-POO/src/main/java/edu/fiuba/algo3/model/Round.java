package edu.fiuba.algo3.model;

import java.util.ArrayList;
import java.util.List;

public class Round {
    private List<Player> orderTurns = new ArrayList<Player>();
    private int currentPlayerIndex = 0;
    private Board board;
    private int totalRoundNumber = 0;


    public Round(List<Player> orderPlayers, Board board) {
        this.orderTurns = orderPlayers;
        this.board = board;
    }

    public Player getCurrentPlayer() {
        return orderTurns.get(currentPlayerIndex);
    }

    public Player getOponentPlayer() {
        return orderTurns.get((currentPlayerIndex + 1) % orderTurns.size());
    }

    public void playerPassTurn(){
        System.out.println(getCurrentPlayer().getName() + " paso su turno");
        getCurrentPlayer().passTurn();
    }

    public void nextTurn() {
        int attempts = 0;
        int totalPlayers = orderTurns.size();

        do {
            currentPlayerIndex = (currentPlayerIndex + 1) % totalPlayers;
            attempts++;
        } while (getCurrentPlayer().hasPass() && attempts < totalPlayers);
    }

    public boolean isOver() {
        return getCurrentPlayer().hasPass() && getOponentPlayer().hasPass();
    }

    public Player roundWinner(){
        if(!isOver()){return null;}
        Player winner;
        Player player1 = orderTurns.get(0);
        Player player2 = orderTurns.get(1);

        Score score1 = board.getPlayerScore(player1);
        Score score2 = board.getPlayerScore(player2);

        int result = score1.compareTo(score2);
//        if(result > 0){
//            player1.winRound();
//            player2.loseRound();
//            System.out.println(player1.getName() + " gana la ronda");
//            winner = player1;
//        }else {
//            System.out.println("empataron la ronda");
//            winner = null;
//        }

        if (result > 0) {
            player1.winRound();
            player2.loseRound();
            System.out.println(player1.getName() + " gana la ronda");
            winner = player1;
        } else if (result < 0) {
            player2.winRound();
            player1.loseRound();
            System.out.println(player2.getName() + " gana la ronda");
            winner = player2;
        } else {
            // empate
            System.out.println("Empataron la ronda");
            winner = null;
        }

        this.board.clearFields();
        return winner;
    }




}
