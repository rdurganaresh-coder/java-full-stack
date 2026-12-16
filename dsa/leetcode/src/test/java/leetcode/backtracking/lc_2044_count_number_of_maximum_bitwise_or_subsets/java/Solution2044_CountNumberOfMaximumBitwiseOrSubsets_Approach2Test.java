package leetcode.backtracking.lc_2044_count_number_of_maximum_bitwise_or_subsets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach2}.
 * Problem: Count Number of Maximum Bitwise-OR Subsets - https://leetcode.com/problems/count-number-of-maximum-bitwise-or-subsets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach2Test {

    private final Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach2 solution = new Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1]
        // Output: 2
        int[] nums = new int[]{3, 1};
        int expected = 2;

        int actual = solution.countMaxOrSubsets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,2]
        // Output: 7
        int[] nums = new int[]{2, 2, 2};
        int expected = 7;

        int actual = solution.countMaxOrSubsets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,2,1,5]
        // Output: 6
        int[] nums = new int[]{3, 2, 1, 5};
        int expected = 6;

        int actual = solution.countMaxOrSubsets(nums);

        assertEquals(expected, actual);
    }
}
