package com.automaton;

public class FixedAutomaton extends Automaton {

    @Override
    protected State next(State state, char symbol) {
        return switch (state) {
            case S -> symbol == 'T' ? State.ONE : State.S;
            case ONE -> symbol == 'E' ? State.TWO : restart(symbol);
            case TWO -> symbol == 'S' ? State.THREE : restart(symbol);
            case THREE -> symbol == 'T' ? State.F : restart(symbol);
            case F -> State.F;
        };
    }

    private static State restart(char symbol) {
        return symbol == 'T' ? State.ONE : State.S;
    }
}
