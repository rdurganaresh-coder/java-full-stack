package leetcode.dp.lc_0410_split_array_largest_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0410_SplitArrayLargestSum_Approach3}.
 * Problem: Split Array Largest Sum - https://leetcode.com/problems/split-array-largest-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0410_SplitArrayLargestSum_Approach3Test {

    private final Solution0410_SplitArrayLargestSum_Approach3 solution = new Solution0410_SplitArrayLargestSum_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [7,2,5,10,8], k = 2
        // Output: 18
        int[] nums = new int[]{7, 2, 5, 10, 8};
        int k = 2;
        int expected = 18;

        int actual = solution.splitArray(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5], k = 2
        // Output: 9
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int k = 2;
        int expected = 9;

        int actual = solution.splitArray(nums, k);

        assertEquals(expected, actual);
    }
}
