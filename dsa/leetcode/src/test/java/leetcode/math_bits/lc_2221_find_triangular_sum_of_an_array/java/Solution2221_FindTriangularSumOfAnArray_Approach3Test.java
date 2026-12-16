package leetcode.math_bits.lc_2221_find_triangular_sum_of_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2221_FindTriangularSumOfAnArray_Approach3}.
 * Problem: Find Triangular Sum of an Array - https://leetcode.com/problems/find-triangular-sum-of-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2221_FindTriangularSumOfAnArray_Approach3Test {

    private final Solution2221_FindTriangularSumOfAnArray_Approach3 solution = new Solution2221_FindTriangularSumOfAnArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5]
        // Output: 8
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int expected = 8;

        int actual = solution.triangularSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5]
        // Output: 5
        int[] nums = new int[]{5};
        int expected = 5;

        int actual = solution.triangularSum(nums);

        assertEquals(expected, actual);
    }
}
