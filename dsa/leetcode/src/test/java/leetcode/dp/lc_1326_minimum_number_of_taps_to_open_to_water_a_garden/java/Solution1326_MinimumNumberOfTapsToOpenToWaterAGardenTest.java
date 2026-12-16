package leetcode.dp.lc_1326_minimum_number_of_taps_to_open_to_water_a_garden.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden}.
 * Problem: Minimum Number of Taps to Open to Water a Garden - https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1326_MinimumNumberOfTapsToOpenToWaterAGardenTest {

    private final Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden solution = new Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, ranges = [3,4,1,1,0,0]
        // Output: 1
        int n = 5;
        int[] ranges = new int[]{3, 4, 1, 1, 0, 0};
        int expected = 1;

        int actual = solution.minTaps(n, ranges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, ranges = [0,0,0,0]
        // Output: -1
        int n = 3;
        int[] ranges = new int[]{0, 0, 0, 0};
        int expected = -1;

        int actual = solution.minTaps(n, ranges);

        assertEquals(expected, actual);
    }
}
