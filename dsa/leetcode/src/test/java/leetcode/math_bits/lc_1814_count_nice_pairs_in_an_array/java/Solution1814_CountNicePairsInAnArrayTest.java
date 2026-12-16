package leetcode.math_bits.lc_1814_count_nice_pairs_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1814_CountNicePairsInAnArray}.
 * Problem: Count Nice Pairs in an Array - https://leetcode.com/problems/count-nice-pairs-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1814_CountNicePairsInAnArrayTest {

    private final Solution1814_CountNicePairsInAnArray solution = new Solution1814_CountNicePairsInAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [42,11,1,97]
        // Output: 2
        int[] nums = new int[]{42, 11, 1, 97};
        int expected = 2;

        int actual = solution.countNicePairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [13,10,35,24,76]
        // Output: 4
        int[] nums = new int[]{13, 10, 35, 24, 76};
        int expected = 4;

        int actual = solution.countNicePairs(nums);

        assertEquals(expected, actual);
    }
}
