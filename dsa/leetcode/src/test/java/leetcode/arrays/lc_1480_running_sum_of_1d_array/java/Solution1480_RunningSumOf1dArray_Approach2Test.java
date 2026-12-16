package leetcode.arrays.lc_1480_running_sum_of_1d_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1480_RunningSumOf1dArray_Approach2}.
 * Problem: Running Sum of 1d Array - https://leetcode.com/problems/running-sum-of-1d-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1480_RunningSumOf1dArray_Approach2Test {

    private final Solution1480_RunningSumOf1dArray_Approach2 solution = new Solution1480_RunningSumOf1dArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: [1,3,6,10]
        int[] nums = new int[]{1, 2, 3, 4};
        int[] expected = new int[]{1, 3, 6, 10};

        int[] actual = solution.runningSum(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,1,1]
        // Output: [1,2,3,4,5]
        int[] nums = new int[]{1, 1, 1, 1, 1};
        int[] expected = new int[]{1, 2, 3, 4, 5};

        int[] actual = solution.runningSum(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,1,2,10,1]
        // Output: [3,4,6,16,17]
        int[] nums = new int[]{3, 1, 2, 10, 1};
        int[] expected = new int[]{3, 4, 6, 16, 17};

        int[] actual = solution.runningSum(nums);

        assertArrayEquals(expected, actual);
    }
}
