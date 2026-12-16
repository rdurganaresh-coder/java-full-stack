package leetcode.math_bits.lc_0908_smallest_range_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0908_SmallestRangeI}.
 * Problem: Smallest Range I - https://leetcode.com/problems/smallest-range-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0908_SmallestRangeITest {

    private final Solution0908_SmallestRangeI solution = new Solution0908_SmallestRangeI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1], k = 0
        // Output: 0
        int[] nums = new int[]{1};
        int k = 0;
        int expected = 0;

        int actual = solution.smallestRangeI(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,10], k = 2
        // Output: 6
        int[] nums = new int[]{0, 10};
        int k = 2;
        int expected = 6;

        int actual = solution.smallestRangeI(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,3,6], k = 3
        // Output: 0
        int[] nums = new int[]{1, 3, 6};
        int k = 3;
        int expected = 0;

        int actual = solution.smallestRangeI(nums, k);

        assertEquals(expected, actual);
    }
}
