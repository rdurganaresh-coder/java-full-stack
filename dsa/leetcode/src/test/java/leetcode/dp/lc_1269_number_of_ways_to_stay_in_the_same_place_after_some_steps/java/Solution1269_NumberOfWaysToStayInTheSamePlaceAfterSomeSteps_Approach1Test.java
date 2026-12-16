package leetcode.dp.lc_1269_number_of_ways_to_stay_in_the_same_place_after_some_steps.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1}.
 * Problem: Number of Ways to Stay in the Same Place After Some Steps - https://leetcode.com/problems/number-of-ways-to-stay-in-the-same-place-after-some-steps/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1Test {

    private final Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1 solution = new Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  steps = 3, arrLen = 2
        // Output: 4
        int steps = 3;
        int arrLen = 2;
        int expected = 4;

        int actual = solution.numWays(steps, arrLen);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  steps = 2, arrLen = 4
        // Output: 2
        int steps = 2;
        int arrLen = 4;
        int expected = 2;

        int actual = solution.numWays(steps, arrLen);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  steps = 4, arrLen = 2
        // Output: 8
        int steps = 4;
        int arrLen = 2;
        int expected = 8;

        int actual = solution.numWays(steps, arrLen);

        assertEquals(expected, actual);
    }
}
