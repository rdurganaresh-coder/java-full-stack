package leetcode.arrays.lc_3096_minimum_levels_to_gain_more_points.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3096_MinimumLevelsToGainMorePoints}.
 * Problem: Minimum Levels to Gain More Points - https://leetcode.com/problems/minimum-levels-to-gain-more-points/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3096_MinimumLevelsToGainMorePointsTest {

    private final Solution3096_MinimumLevelsToGainMorePoints solution = new Solution3096_MinimumLevelsToGainMorePoints();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  possible = [1,0,1,0]
        // Output: 1
        int[] possible = new int[]{1, 0, 1, 0};
        int expected = 1;

        int actual = solution.minimumLevels(possible);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  possible = [1,1,1,1,1]
        // Output: 3
        int[] possible = new int[]{1, 1, 1, 1, 1};
        int expected = 3;

        int actual = solution.minimumLevels(possible);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  possible = [0,0]
        // Output: -1
        int[] possible = new int[]{0, 0};
        int expected = -1;

        int actual = solution.minimumLevels(possible);

        assertEquals(expected, actual);
    }
}
