package leetcode.strings.lc_1807_evaluate_the_bracket_pairs_of_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1807_EvaluateTheBracketPairsOfAString_Approach2}.
 * Problem: Evaluate the Bracket Pairs of a String - https://leetcode.com/problems/evaluate-the-bracket-pairs-of-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1807_EvaluateTheBracketPairsOfAString_Approach2Test {

    private final Solution1807_EvaluateTheBracketPairsOfAString_Approach2 solution = new Solution1807_EvaluateTheBracketPairsOfAString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "(name)is(age)yearsold", knowledge = [["name","bob"],["age","two"]]
        // Output: "bobistwoyearsold"
        String s = "(name)is(age)yearsold";
        List<List<String>> knowledge = new ArrayList<>(List.of(List.of("name", "bob"), List.of("age", "two")));
        String expected = "bobistwoyearsold";

        String actual = solution.evaluate(s, knowledge);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "hi(name)", knowledge = [["a","b"]]
        // Output: "hi?"
        String s = "hi(name)";
        List<List<String>> knowledge = new ArrayList<>(List.of(List.of("a", "b")));
        String expected = "hi?";

        String actual = solution.evaluate(s, knowledge);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "(a)(a)(a)aaa", knowledge = [["a","yes"]]
        // Output: "yesyesyesaaa"
        String s = "(a)(a)(a)aaa";
        List<List<String>> knowledge = new ArrayList<>(List.of(List.of("a", "yes")));
        String expected = "yesyesyesaaa";

        String actual = solution.evaluate(s, knowledge);

        assertEquals(expected, actual);
    }
}
