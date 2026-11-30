package com.automaton;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class AutomatonTest {
    private final Automaton diagram = new DiagramAutomaton();
    private final Automaton fixed = new FixedAutomaton();

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "abcTESTabc, F",
            "TEST, F",
            "TESTabc, F",
            "abcTEST, F",
            "TESTTEST, F",
            "aTESTbTEST, F",
            "abcTES, 3",
            "TES, 3",
            "abcTE, 2",
            "TE, 2",
            "abcT, 1",
            "T, 1",
            "abc, S",
            "'', S",
            "' ', S",
            "test, S",
            "TESt, S",
            "TESx, S",
            "TEx, S",
            "Tx, S",
            "abcTESabc, S",
            "TExT, 1",
            "'T E S T', 1",
            "ТЕСТ, S"
    })
    public void testDiagramAutomaton(String input, String expected) {
        Assertions.assertEquals(expected, diagram.run(input).toString());
    }

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "abcTESTabc, F",
            "TEST, F",
            "TESTabc, F",
            "abcTEST, F",
            "TESTTEST, F",
            "aTESTbTEST, F",
            "abcTES, 3",
            "TES, 3",
            "abcTE, 2",
            "TE, 2",
            "abcT, 1",
            "T, 1",
            "abc, S",
            "'', S",
            "' ', S",
            "test, S",
            "TESt, S",
            "TESx, S",
            "TEx, S",
            "Tx, S",
            "abcTESabc, S",
            "TExT, 1",
            "'T E S T', 1",
            "ТЕСТ, S"
    })
    public void testFixedAutomaton(String input, String expected) {
        Assertions.assertEquals(expected, fixed.run(input).toString());
    }

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "TTEST, 1",
            "TETEST, 1",
            "TTTTEST, 1",
            "abcTTESTabc, S",
            "TETESTabc, S"
    })
    public void testDiagramAutomatonMissesTestAfterExtraT(String input, String expected) {
        Assertions.assertEquals(expected, diagram.run(input).toString());
    }

    @ParameterizedTest(name = "\"{0}\" -> F")
    @ValueSource(strings = {"TTEST", "TETEST", "TTTTEST", "abcTTESTabc", "TETESTabc", "TTETEST"})
    public void testFixedAutomatonFindsTestAfterExtraT(String input) {
        Assertions.assertEquals(State.F, fixed.run(input));
    }

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "TT, 1",
            "TET, 1",
            "TTE, 2",
            "TTES, 3",
            "TETES, 3"
    })
    public void testFixedAutomatonIntermediateStates(String input, String expected) {
        Assertions.assertEquals(expected, fixed.run(input).toString());
    }

    @Test
    public void testNullInputThrowsException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> diagram.run(null));
        Assertions.assertThrows(IllegalArgumentException.class, () -> fixed.run(null));
    }
}
