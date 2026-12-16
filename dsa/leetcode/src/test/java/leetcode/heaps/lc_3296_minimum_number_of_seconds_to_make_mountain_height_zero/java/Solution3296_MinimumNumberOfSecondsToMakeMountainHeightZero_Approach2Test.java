package leetcode.heaps.lc_3296_minimum_number_of_seconds_to_make_mountain_height_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2}.
 * Problem: Minimum Number of Seconds to Make Mountain Height Zero - https://leetcode.com/problems/minimum-number-of-seconds-to-make-mountain-height-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2Test {

    private final Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2 solution = new Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mountainHeight = 4, workerTimes = [2,1,1]
        // Output: 3
        int h = 4;
        int[] t = new int[]{2, 1, 1};
        long expected = 3L;

        long actual = solution.minNumberOfSeconds(h, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mountainHeight = 10, workerTimes = [3,2,2,4]
        // Output: 12
        int h = 10;
        int[] t = new int[]{3, 2, 2, 4};
        long expected = 12L;

        long actual = solution.minNumberOfSeconds(h, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  mountainHeight = 5, workerTimes = [1]
        // Output: 15
        int h = 5;
        int[] t = new int[]{1};
        long expected = 15L;

        long actual = solution.minNumberOfSeconds(h, t);

        assertEquals(expected, actual);
    }
}
