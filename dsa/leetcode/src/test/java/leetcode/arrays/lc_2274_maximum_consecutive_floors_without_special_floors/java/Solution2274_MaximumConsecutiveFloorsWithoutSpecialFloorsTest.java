package leetcode.arrays.lc_2274_maximum_consecutive_floors_without_special_floors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors}.
 * Problem: Maximum Consecutive Floors Without Special Floors - https://leetcode.com/problems/maximum-consecutive-floors-without-special-floors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloorsTest {

    private final Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors solution = new Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  bottom = 2, top = 9, special = [4,6]
        // Output: 3
        int bottom = 2;
        int top = 9;
        int[] special = new int[]{4, 6};
        int expected = 3;

        int actual = solution.maxConsecutive(bottom, top, special);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  bottom = 6, top = 8, special = [7,6,8]
        // Output: 0
        int bottom = 6;
        int top = 8;
        int[] special = new int[]{7, 6, 8};
        int expected = 0;

        int actual = solution.maxConsecutive(bottom, top, special);

        assertEquals(expected, actual);
    }
}
