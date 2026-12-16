package leetcode.binary_search.lc_1004_max_consecutive_ones_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1004_MaxConsecutiveOnesIii_Approach2}.
 * Problem: Max Consecutive Ones III - https://leetcode.com/problems/max-consecutive-ones-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1004_MaxConsecutiveOnesIii_Approach2Test {

    private final Solution1004_MaxConsecutiveOnesIii_Approach2 solution = new Solution1004_MaxConsecutiveOnesIii_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
        // Output: 6
        int[] nums = new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        int k = 2;
        int expected = 6;

        int actual = solution.longestOnes(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
        // Output: 10
        int[] nums = new int[]{0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1};
        int k = 3;
        int expected = 10;

        int actual = solution.longestOnes(nums, k);

        assertEquals(expected, actual);
    }
}
