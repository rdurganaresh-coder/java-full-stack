package leetcode.heaps.lc_2386_find_the_k_sum_of_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2386_FindTheKSumOfAnArray}.
 * Problem: Find the K-Sum of an Array - https://leetcode.com/problems/find-the-k-sum-of-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2386_FindTheKSumOfAnArrayTest {

    private final Solution2386_FindTheKSumOfAnArray solution = new Solution2386_FindTheKSumOfAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,4,-2], k = 5
        // Output: 2
        int[] nums = new int[]{2, 4, -2};
        int k = 5;
        long expected = 2L;

        long actual = solution.kSum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,-2,3,4,-10,12], k = 16
        // Output: 10
        int[] nums = new int[]{1, -2, 3, 4, -10, 12};
        int k = 16;
        long expected = 10L;

        long actual = solution.kSum(nums, k);

        assertEquals(expected, actual);
    }
}
