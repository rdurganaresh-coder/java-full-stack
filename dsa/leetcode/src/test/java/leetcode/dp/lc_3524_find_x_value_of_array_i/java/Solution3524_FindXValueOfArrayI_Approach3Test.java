package leetcode.dp.lc_3524_find_x_value_of_array_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3524_FindXValueOfArrayI_Approach3}.
 * Problem: Find X Value of Array I - https://leetcode.com/problems/find-x-value-of-array-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3524_FindXValueOfArrayI_Approach3Test {

    private final Solution3524_FindXValueOfArrayI_Approach3 solution = new Solution3524_FindXValueOfArrayI_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5], k = 3
        // Output: [9,2,4]
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int k = 3;
        long[] expected = new long[]{9L, 2L, 4L};

        long[] actual = solution.resultArray(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,4,8,16,32], k = 4
        // Output: [18,1,2,0]
        int[] nums = new int[]{1, 2, 4, 8, 16, 32};
        int k = 4;
        long[] expected = new long[]{18L, 1L, 2L, 0L};

        long[] actual = solution.resultArray(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,2,1,1], k = 2
        // Output: [9,6]
        int[] nums = new int[]{1, 1, 2, 1, 1};
        int k = 2;
        long[] expected = new long[]{9L, 6L};

        long[] actual = solution.resultArray(nums, k);

        assertArrayEquals(expected, actual);
    }
}
