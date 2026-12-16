package leetcode.backtracking.lc_1096_brace_expansion_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1096_BraceExpansionIi_Approach3}.
 * Problem: Brace Expansion II - https://leetcode.com/problems/brace-expansion-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1096_BraceExpansionIi_Approach3Test {

    private final Solution1096_BraceExpansionIi_Approach3 solution = new Solution1096_BraceExpansionIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  expression = "{a,b}{c,{d,e}}"
        // Output: ["ac","ad","ae","bc","bd","be"]
        String expression = "{a,b}{c,{d,e}}";
        List<String> expected = List.of("ac", "ad", "ae", "bc", "bd", "be");

        List<String> actual = solution.braceExpansionII(expression);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  expression = "{{a,z},a{b,c},{ab,z}}"
        // Output: ["a","ab","ac","z"]
        String expression = "{{a,z},a{b,c},{ab,z}}";
        List<String> expected = List.of("a", "ab", "ac", "z");

        List<String> actual = solution.braceExpansionII(expression);

        assertEquals(expected, actual);
    }
}
