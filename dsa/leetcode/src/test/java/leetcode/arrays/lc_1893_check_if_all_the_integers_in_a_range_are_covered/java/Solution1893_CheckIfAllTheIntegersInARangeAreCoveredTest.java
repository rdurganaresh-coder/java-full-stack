package leetcode.arrays.lc_1893_check_if_all_the_integers_in_a_range_are_covered.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1893_CheckIfAllTheIntegersInARangeAreCovered}.
 * Problem: Check if All the Integers in a Range Are Covered - https://leetcode.com/problems/check-if-all-the-integers-in-a-range-are-covered/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1893_CheckIfAllTheIntegersInARangeAreCoveredTest {

    private final Solution1893_CheckIfAllTheIntegersInARangeAreCovered solution = new Solution1893_CheckIfAllTheIntegersInARangeAreCovered();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ranges = [[1,2],[3,4],[5,6]], left = 2, right = 5
        // Output: true
        int[][] ranges = new int[][]{{1, 2}, {3, 4}, {5, 6}};
        int left = 2;
        int right = 5;
        boolean expected = true;

        boolean actual = solution.isCovered(ranges, left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ranges = [[1,10],[10,20]], left = 21, right = 21
        // Output: false
        int[][] ranges = new int[][]{{1, 10}, {10, 20}};
        int left = 21;
        int right = 21;
        boolean expected = false;

        boolean actual = solution.isCovered(ranges, left, right);

        assertEquals(expected, actual);
    }
}
