package leetcode.dp.lc_2400_number_of_ways_to_reach_a_position_after_exactly_k_steps.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps}.
 * Problem: Number of Ways to Reach a Position After Exactly k Steps - https://leetcode.com/problems/number-of-ways-to-reach-a-position-after-exactly-k-steps/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2400_NumberOfWaysToReachAPositionAfterExactlyKStepsTest {

    private final Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps solution = new Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  startPos = 1, endPos = 2, k = 3
        // Output: 3
        int startPos = 1;
        int endPos = 2;
        int k = 3;
        int expected = 3;

        int actual = solution.numberOfWays(startPos, endPos, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  startPos = 2, endPos = 5, k = 10
        // Output: 0
        int startPos = 2;
        int endPos = 5;
        int k = 10;
        int expected = 0;

        int actual = solution.numberOfWays(startPos, endPos, k);

        assertEquals(expected, actual);
    }
}
