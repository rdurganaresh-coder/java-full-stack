package leetcode.two_pointers.lc_2841_maximum_sum_of_almost_unique_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach2}.
 * Problem: Maximum Sum of Almost Unique Subarray - https://leetcode.com/problems/maximum-sum-of-almost-unique-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach2Test {

    private final Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach2 solution = new Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,6,7,3,1,7], m = 3, k = 4
        // Output: 18
        List<Integer> nums = new ArrayList<>(List.of(2, 6, 7, 3, 1, 7));
        int m = 3;
        int k = 4;
        long expected = 18L;

        long actual = solution.maxSum(nums, m, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,9,9,2,4,5,4], m = 1, k = 3
        // Output: 23
        List<Integer> nums = new ArrayList<>(List.of(5, 9, 9, 2, 4, 5, 4));
        int m = 1;
        int k = 3;
        long expected = 23L;

        long actual = solution.maxSum(nums, m, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,1,2,1,2,1], m = 3, k = 3
        // Output: 0
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 1, 2, 1, 2, 1));
        int m = 3;
        int k = 3;
        long expected = 0L;

        long actual = solution.maxSum(nums, m, k);

        assertEquals(expected, actual);
    }
}
