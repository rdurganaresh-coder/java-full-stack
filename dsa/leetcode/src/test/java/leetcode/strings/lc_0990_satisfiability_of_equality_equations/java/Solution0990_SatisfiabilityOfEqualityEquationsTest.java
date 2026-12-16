package leetcode.strings.lc_0990_satisfiability_of_equality_equations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0990_SatisfiabilityOfEqualityEquations}.
 * Problem: Satisfiability of Equality Equations - https://leetcode.com/problems/satisfiability-of-equality-equations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0990_SatisfiabilityOfEqualityEquationsTest {

    private final Solution0990_SatisfiabilityOfEqualityEquations solution = new Solution0990_SatisfiabilityOfEqualityEquations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  equations = ["a==b","b!=a"]
        // Output: false
        String[] equations = new String[]{"a==b", "b!=a"};
        boolean expected = false;

        boolean actual = solution.equationsPossible(equations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  equations = ["b==a","a==b"]
        // Output: true
        String[] equations = new String[]{"b==a", "a==b"};
        boolean expected = true;

        boolean actual = solution.equationsPossible(equations);

        assertEquals(expected, actual);
    }
}
