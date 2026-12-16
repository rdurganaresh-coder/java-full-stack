package leetcode.arrays.lc_1224_maximum_equal_frequency.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1224_MaximumEqualFrequency_Approach2}.
 * Problem: Maximum Equal Frequency - https://leetcode.com/problems/maximum-equal-frequency/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1224_MaximumEqualFrequency_Approach2Test {

    private final Solution1224_MaximumEqualFrequency_Approach2 solution = new Solution1224_MaximumEqualFrequency_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,2,1,1,5,3,3,5]
        // Output: 7
        int[] nums = new int[]{2, 2, 1, 1, 5, 3, 3, 5};
        int expected = 7;

        int actual = solution.maxEqualFreq(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,2,2,2,3,3,3,4,4,4,5]
        // Output: 13
        int[] nums = new int[]{1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5};
        int expected = 13;

        int actual = solution.maxEqualFreq(nums);

        assertEquals(expected, actual);
    }
}
