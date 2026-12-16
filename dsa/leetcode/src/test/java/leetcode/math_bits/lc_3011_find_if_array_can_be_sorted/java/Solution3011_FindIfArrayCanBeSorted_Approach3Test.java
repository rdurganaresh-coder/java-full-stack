package leetcode.math_bits.lc_3011_find_if_array_can_be_sorted.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3011_FindIfArrayCanBeSorted_Approach3}.
 * Problem: Find if Array Can Be Sorted - https://leetcode.com/problems/find-if-array-can-be-sorted/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3011_FindIfArrayCanBeSorted_Approach3Test {

    private final Solution3011_FindIfArrayCanBeSorted_Approach3 solution = new Solution3011_FindIfArrayCanBeSorted_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [8,4,2,30,15]
        // Output: true
        int[] nums = new int[]{8, 4, 2, 30, 15};
        boolean expected = true;

        boolean actual = solution.canSortArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5]
        // Output: true
        int[] nums = new int[]{1, 2, 3, 4, 5};
        boolean expected = true;

        boolean actual = solution.canSortArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,16,8,4,2]
        // Output: false
        int[] nums = new int[]{3, 16, 8, 4, 2};
        boolean expected = false;

        boolean actual = solution.canSortArray(nums);

        assertEquals(expected, actual);
    }
}
