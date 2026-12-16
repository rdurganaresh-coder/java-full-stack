package leetcode.dp.lc_0907_sum_of_subarray_minimums.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0907_SumOfSubarrayMinimums_Approach1}.
 * Problem: Sum of Subarray Minimums - https://leetcode.com/problems/sum-of-subarray-minimums/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0907_SumOfSubarrayMinimums_Approach1Test {

    private final Solution0907_SumOfSubarrayMinimums_Approach1 solution = new Solution0907_SumOfSubarrayMinimums_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [3,1,2,4]
        // Output: 17
        int[] arr = new int[]{3, 1, 2, 4};
        int expected = 17;

        int actual = solution.sumSubarrayMins(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [11,81,94,43,3]
        // Output: 444
        int[] arr = new int[]{11, 81, 94, 43, 3};
        int expected = 444;

        int actual = solution.sumSubarrayMins(arr);

        assertEquals(expected, actual);
    }
}
