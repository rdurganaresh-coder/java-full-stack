package leetcode.math_bits.lc_1998_gcd_sort_of_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1998_GcdSortOfAnArray_Approach2}.
 * Problem: GCD Sort of an Array - https://leetcode.com/problems/gcd-sort-of-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1998_GcdSortOfAnArray_Approach2Test {

    private final Solution1998_GcdSortOfAnArray_Approach2 solution = new Solution1998_GcdSortOfAnArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [7,21,3]
        // Output: true
        int[] nums = new int[]{7, 21, 3};
        boolean expected = true;

        boolean actual = solution.gcdSort(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,2,6,2]
        // Output: false
        int[] nums = new int[]{5, 2, 6, 2};
        boolean expected = false;

        boolean actual = solution.gcdSort(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [10,5,9,3,15]
        // Output: true
        int[] nums = new int[]{10, 5, 9, 3, 15};
        boolean expected = true;

        boolean actual = solution.gcdSort(nums);

        assertEquals(expected, actual);
    }
}
