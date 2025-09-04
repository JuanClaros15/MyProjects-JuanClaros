package edu.fiuba.algo3.model;

import org.jetbrains.annotations.NotNull;

public class Score {
    private int value;

    public Score(int value) {
        this.value = value;
    }

    public Score addScore(Score other) {
        return new Score(this.value + other.value);
    }

    public Score add(int score){
        value += score;
        return new Score(value);
    }

    public int getValue() {
        return this.value;
    }

    public boolean equals(@NotNull Score other) {
        return(value == other.getValue());
    }
    public int compareTo(@NotNull Score other) {
        return Integer.compare (this.value, other.getValue());
    }
}
