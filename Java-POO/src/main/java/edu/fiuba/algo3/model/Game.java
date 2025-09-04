package edu.fiuba.algo3.model;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Game {
    private Player player1;
    private Player player2;
    private Board board;
    private Round curretRound;
    private int roundNumber = 1;

    public Game(Player player1, Player player2, Board board) {
        this.player1 = player1;
        this.player2 = player2;
        this.board = board;
    }

    public void startNewRound(){
        player1.resetTurn();
        player2.resetTurn();
        List<Player> turnsOrder = this.turnOrderMaker();
        this.curretRound = new Round(turnsOrder, this.board);
        System.out.println("Comienza la ronda " + this.roundNumber);
        this.roundNumber++;
    }

    public Player getWinner(){

        // ambos jugadores ganan las dos rondas
        if(this.player1.getRoundsWon() == 2) return player1;
        if(this.player2.getRoundsWon() == 2) return player2;

        // uno le gana al otro en rondas, por ejemplo empate doble y una ronda ganada para uno de los jugadores
        if(this.player1.getRoundsWon() > this.player2.getRoundsWon()) return player1;
        if(this.player2.getRoundsWon() > this.player1.getRoundsWon()) return player2;

        return null;
    }

    public boolean gameOver(){
        return (
                this.player1.getLifes() <= 0 || this.player2.getLifes() <= 0 || this.getRoundNumber() == 4);
    }

    private @NotNull List<Player> turnOrderMaker(){
        List<Player> order = new ArrayList<>();
        Random rand = new Random();
        boolean player1Turn = rand.nextBoolean();
        if(player1Turn){
            order.add(this.player1);
            order.add(this.player2);
        }
        else{
            order.add(this.player2);
            order.add(this.player1);
        }
        return order;
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public Board getBoard() {return board;}

    public Round getCurrentRound() {
        return curretRound;
    }
    public int getRoundNumber() {return roundNumber;}

}
