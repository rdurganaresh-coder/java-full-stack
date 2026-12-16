package leetcode.dp.lc_1911_maximum_alternating_subsequence_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1911_MaximumAlternatingSubsequenceSum}.
 * Problem: Maximum Alternating Subsequence Sum - https://leetcode.com/problems/maximum-alternating-subsequence-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1911_MaximumAlternatingSubsequenceSumTest {

    private final Solution1911_MaximumAlternatingSubsequenceSum solution = new Solution1911_MaximumAlternatingSubsequenceSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,2,5,3]
        // Output: 7
        int[] nums = new int[]{4, 2, 5, 3};
        long expected = 7L;

        long actual = solution.maxAlternatingSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,6,7,8]
        // Output: 8
        int[] nums = new int[]{5, 6, 7, 8};
        long expected = 8L;

        long actual = solution.maxAlternatingSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [6,2,1,2,4,5]
        // Output: 10
        int[] nums = new int[]{6, 2, 1, 2, 4, 5};
        long expected = 10L;

        long actual = solution.maxAlternatingSum(nums);

        assertEquals(expected, actual);
    }
}
