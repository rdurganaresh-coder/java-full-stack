package leetcode.dp.lc_1425_constrained_subsequence_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1425_ConstrainedSubsequenceSum_Approach3}.
 * Problem: Constrained Subsequence Sum - https://leetcode.com/problems/constrained-subsequence-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1425_ConstrainedSubsequenceSum_Approach3Test {

    private final Solution1425_ConstrainedSubsequenceSum_Approach3 solution = new Solution1425_ConstrainedSubsequenceSum_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,2,-10,5,20], k = 2
        // Output: 37
        int[] nums = new int[]{10, 2, -10, 5, 20};
        int k = 2;
        int expected = 37;

        int actual = solution.constrainedSubsetSum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,-2,-3], k = 1
        // Output: -1
        int[] nums = new int[]{-1, -2, -3};
        int k = 1;
        int expected = -1;

        int actual = solution.constrainedSubsetSum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [10,-2,-10,-5,20], k = 2
        // Output: 23
        int[] nums = new int[]{10, -2, -10, -5, 20};
        int k = 2;
        int expected = 23;

        int actual = solution.constrainedSubsetSum(nums, k);

        assertEquals(expected, actual);
    }
}
