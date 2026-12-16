package leetcode.math_bits.lc_0640_solve_the_equation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0640_SolveTheEquation_Approach1}.
 * Problem: Solve the Equation - https://leetcode.com/problems/solve-the-equation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0640_SolveTheEquation_Approach1Test {

    private final Solution0640_SolveTheEquation_Approach1 solution = new Solution0640_SolveTheEquation_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  equation = "x+5-3+x=6+x-2"
        // Output: "x=2"
        String equation = "x+5-3+x=6+x-2";
        String expected = "x=2";

        String actual = solution.solveEquation(equation);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  equation = "x=x"
        // Output: "Infinite solutions"
        String equation = "x=x";
        String expected = "Infinite solutions";

        String actual = solution.solveEquation(equation);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  equation = "2x=x"
        // Output: "x=0"
        String equation = "2x=x";
        String expected = "x=0";

        String actual = solution.solveEquation(equation);

        assertEquals(expected, actual);
    }
}
