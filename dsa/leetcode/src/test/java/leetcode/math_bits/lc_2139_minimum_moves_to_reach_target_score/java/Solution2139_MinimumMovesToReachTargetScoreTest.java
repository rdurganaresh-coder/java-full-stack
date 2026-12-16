package leetcode.math_bits.lc_2139_minimum_moves_to_reach_target_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2139_MinimumMovesToReachTargetScore}.
 * Problem: Minimum Moves to Reach Target Score - https://leetcode.com/problems/minimum-moves-to-reach-target-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2139_MinimumMovesToReachTargetScoreTest {

    private final Solution2139_MinimumMovesToReachTargetScore solution = new Solution2139_MinimumMovesToReachTargetScore();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = 5, maxDoubles = 0
        // Output: 4
        int target = 5;
        int maxDoubles = 0;
        int expected = 4;

        int actual = solution.minMoves(target, maxDoubles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = 19, maxDoubles = 2
        // Output: 7
        int target = 19;
        int maxDoubles = 2;
        int expected = 7;

        int actual = solution.minMoves(target, maxDoubles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  target = 10, maxDoubles = 4
        // Output: 4
        int target = 10;
        int maxDoubles = 4;
        int expected = 4;

        int actual = solution.minMoves(target, maxDoubles);

        assertEquals(expected, actual);
    }
}
