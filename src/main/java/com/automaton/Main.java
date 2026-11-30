package com.automaton;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> inputs = args.length > 0 ? List.of(args) : List.of("abcTESTabc", "abcTES", "TTEST", "TETEST");
        Automaton diagram = new DiagramAutomaton();
        Automaton fixed = new FixedAutomaton();

        for (String input : inputs) {
            System.out.println("\"" + input + "\" -> за схемою: " + diagram.run(input)
                    + ", виправлений: " + fixed.run(input));
        }
    }
}
