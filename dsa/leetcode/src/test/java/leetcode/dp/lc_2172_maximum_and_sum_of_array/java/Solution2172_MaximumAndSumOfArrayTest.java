package leetcode.dp.lc_2172_maximum_and_sum_of_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2172_MaximumAndSumOfArray}.
 * Problem: Maximum AND Sum of Array - https://leetcode.com/problems/maximum-and-sum-of-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2172_MaximumAndSumOfArrayTest {

    private final Solution2172_MaximumAndSumOfArray solution = new Solution2172_MaximumAndSumOfArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5,6], numSlots = 3
        // Output: 9
        int[] nums = new int[]{1, 2, 3, 4, 5, 6};
        int numSlots = 3;
        int expected = 9;

        int actual = solution.maximumANDSum(nums, numSlots);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,10,4,7,1], numSlots = 9
        // Output: 24
        int[] nums = new int[]{1, 3, 10, 4, 7, 1};
        int numSlots = 9;
        int expected = 24;

        int actual = solution.maximumANDSum(nums, numSlots);

        assertEquals(expected, actual);
    }
}
