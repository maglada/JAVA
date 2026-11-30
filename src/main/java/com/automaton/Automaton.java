package com.automaton;

public abstract class Automaton {

    public State run(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Вхідний рядок не може бути null");
        }
        State state = State.S;
        for (char symbol : input.toCharArray()) {
            state = next(state, symbol);
        }
        return state;
    }

    protected abstract State next(State state, char symbol);
}
