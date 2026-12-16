package leetcode.dp.lc_0375_guess_number_higher_or_lower_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0375_GuessNumberHigherOrLowerIi_Approach3}.
 * Problem: Guess Number Higher or Lower II - https://leetcode.com/problems/guess-number-higher-or-lower-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0375_GuessNumberHigherOrLowerIi_Approach3Test {

    private final Solution0375_GuessNumberHigherOrLowerIi_Approach3 solution = new Solution0375_GuessNumberHigherOrLowerIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10
        // Output: 16
        int n = 10;
        int expected = 16;

        int actual = solution.getMoneyAmount(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 0
        int n = 1;
        int expected = 0;

        int actual = solution.getMoneyAmount(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2
        // Output: 1
        int n = 2;
        int expected = 1;

        int actual = solution.getMoneyAmount(n);

        assertEquals(expected, actual);
    }
}
