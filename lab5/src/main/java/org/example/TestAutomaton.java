package org.example;

import java.util.Objects;

public class TestAutomaton {

    public State transition(State currentState, char symbol) {
        Objects.requireNonNull(currentState, "Стан не може бути null");

        return switch (currentState) {
            case S -> (symbol == 'T') ? State.ONE : State.S;

            case ONE -> switch (symbol) {
                case 'E' -> State.TWO;
                case 'T' -> State.ONE;
                default -> State.S;
            };

            case TWO -> switch (symbol) {
                case 'S' -> State.THREE;
                case 'T' -> State.ONE;
                default -> State.S;
            };

            case THREE -> switch (symbol) {
                case 'T' -> State.F;
                default -> State.S;
            };

            case F -> State.F;
        };
    }

    public State process(String input) {
        Objects.requireNonNull(input, "Вхідний рядок не може бути null");

        State currentState = State.S;
        for (char symbol : input.toCharArray()) {
            currentState = transition(currentState, symbol);
        }
        return currentState;
    }
}