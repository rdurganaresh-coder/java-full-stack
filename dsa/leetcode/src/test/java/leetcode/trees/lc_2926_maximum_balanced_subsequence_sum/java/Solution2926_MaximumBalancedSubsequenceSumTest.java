package leetcode.trees.lc_2926_maximum_balanced_subsequence_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2926_MaximumBalancedSubsequenceSum}.
 * Problem: Maximum Balanced Subsequence Sum - https://leetcode.com/problems/maximum-balanced-subsequence-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2926_MaximumBalancedSubsequenceSumTest {

    private final Solution2926_MaximumBalancedSubsequenceSum solution = new Solution2926_MaximumBalancedSubsequenceSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,3,5,6]
        // Output: 14
        int[] nums = new int[]{3, 3, 5, 6};
        long expected = 14L;

        long actual = solution.maxBalancedSubsequenceSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,-1,-3,8]
        // Output: 13
        int[] nums = new int[]{5, -1, -3, 8};
        long expected = 13L;

        long actual = solution.maxBalancedSubsequenceSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-2,-1]
        // Output: -1
        int[] nums = new int[]{-2, -1};
        long expected = -1L;

        long actual = solution.maxBalancedSubsequenceSum(nums);

        assertEquals(expected, actual);
    }
}
