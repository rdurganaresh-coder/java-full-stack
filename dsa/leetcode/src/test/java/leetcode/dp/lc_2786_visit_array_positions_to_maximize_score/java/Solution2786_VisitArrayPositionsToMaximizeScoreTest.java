package leetcode.dp.lc_2786_visit_array_positions_to_maximize_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2786_VisitArrayPositionsToMaximizeScore}.
 * Problem: Visit Array Positions to Maximize Score - https://leetcode.com/problems/visit-array-positions-to-maximize-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2786_VisitArrayPositionsToMaximizeScoreTest {

    private final Solution2786_VisitArrayPositionsToMaximizeScore solution = new Solution2786_VisitArrayPositionsToMaximizeScore();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,6,1,9,2], x = 5
        // Output: 13
        int[] nums = new int[]{2, 3, 6, 1, 9, 2};
        int x = 5;
        long expected = 13L;

        long actual = solution.maxScore(nums, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,6,8], x = 3
        // Output: 20
        int[] nums = new int[]{2, 4, 6, 8};
        int x = 3;
        long expected = 20L;

        long actual = solution.maxScore(nums, x);

        assertEquals(expected, actual);
    }
}
