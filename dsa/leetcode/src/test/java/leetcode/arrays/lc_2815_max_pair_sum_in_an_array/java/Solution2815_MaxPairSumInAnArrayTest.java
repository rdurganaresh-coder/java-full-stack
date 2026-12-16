package leetcode.arrays.lc_2815_max_pair_sum_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2815_MaxPairSumInAnArray}.
 * Problem: Max Pair Sum in an Array - https://leetcode.com/problems/max-pair-sum-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2815_MaxPairSumInAnArrayTest {

    private final Solution2815_MaxPairSumInAnArray solution = new Solution2815_MaxPairSumInAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [112,131,411]
        // Output: -1
        int[] nums = new int[]{112, 131, 411};
        int expected = -1;

        int actual = solution.maxSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2536,1613,3366,162]
        // Output: 5902
        int[] nums = new int[]{2536, 1613, 3366, 162};
        int expected = 5902;

        int actual = solution.maxSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [51,71,17,24,42]
        // Output: 88
        int[] nums = new int[]{51, 71, 17, 24, 42};
        int expected = 88;

        int actual = solution.maxSum(nums);

        assertEquals(expected, actual);
    }
}
