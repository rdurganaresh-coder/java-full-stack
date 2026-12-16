package leetcode.binary_search.lc_3449_maximize_the_minimum_game_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3449_MaximizeTheMinimumGameScore_Approach1}.
 * Problem: Maximize the Minimum Game Score - https://leetcode.com/problems/maximize-the-minimum-game-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3449_MaximizeTheMinimumGameScore_Approach1Test {

    private final Solution3449_MaximizeTheMinimumGameScore_Approach1 solution = new Solution3449_MaximizeTheMinimumGameScore_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [2,4], m = 3
        // Output: 4
        int[] pts = new int[]{2, 4};
        int M = 3;
        long expected = 4L;

        long actual = solution.maxScore(pts, M);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [1,2,3], m = 5
        // Output: 2
        int[] pts = new int[]{1, 2, 3};
        int M = 5;
        long expected = 2L;

        long actual = solution.maxScore(pts, M);

        assertEquals(expected, actual);
    }
}
