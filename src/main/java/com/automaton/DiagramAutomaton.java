package com.automaton;

public class DiagramAutomaton extends Automaton {

    @Override
    protected State next(State state, char symbol) {
        return switch (state) {
            case S -> symbol == 'T' ? State.ONE : State.S;
            case ONE -> symbol == 'E' ? State.TWO : State.S;
            case TWO -> symbol == 'S' ? State.THREE : State.S;
            case THREE -> symbol == 'T' ? State.F : State.S;
            case F -> State.F;
        };
    }
}
