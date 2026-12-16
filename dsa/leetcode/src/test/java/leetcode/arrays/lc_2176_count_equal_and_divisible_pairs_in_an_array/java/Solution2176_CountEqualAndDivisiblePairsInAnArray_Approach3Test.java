package leetcode.arrays.lc_2176_count_equal_and_divisible_pairs_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3}.
 * Problem: Count Equal and Divisible Pairs in an Array - https://leetcode.com/problems/count-equal-and-divisible-pairs-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3Test {

    private final Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3 solution = new Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,2,2,2,1,3], k = 2
        // Output: 4
        int[] nums = new int[]{3, 1, 2, 2, 2, 1, 3};
        int k = 2;
        int expected = 4;

        int actual = solution.countPairs(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4], k = 1
        // Output: 0
        int[] nums = new int[]{1, 2, 3, 4};
        int k = 1;
        int expected = 0;

        int actual = solution.countPairs(nums, k);

        assertEquals(expected, actual);
    }
}
