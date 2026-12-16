package leetcode.heaps.lc_2099_find_subsequence_of_length_k_with_the_largest_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2}.
 * Problem: Find Subsequence of Length K With the Largest Sum - https://leetcode.com/problems/find-subsequence-of-length-k-with-the-largest-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2Test {

    private final Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2 solution = new Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,3,3], k = 2
        // Output: [3,3]
        int[] nums = new int[]{2, 1, 3, 3};
        int k = 2;
        int[] expected = new int[]{3, 3};

        int[] actual = solution.maxSubsequence(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,-2,3,4], k = 3
        // Output: [-1,3,4]
        int[] nums = new int[]{-1, -2, 3, 4};
        int k = 3;
        int[] expected = new int[]{-1, 3, 4};

        int[] actual = solution.maxSubsequence(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,4,3,3], k = 2
        // Output: [3,4]
        int[] nums = new int[]{3, 4, 3, 3};
        int k = 2;
        int[] expected = new int[]{3, 4};

        int[] actual = solution.maxSubsequence(nums, k);

        assertArrayEquals(expected, actual);
    }
}
