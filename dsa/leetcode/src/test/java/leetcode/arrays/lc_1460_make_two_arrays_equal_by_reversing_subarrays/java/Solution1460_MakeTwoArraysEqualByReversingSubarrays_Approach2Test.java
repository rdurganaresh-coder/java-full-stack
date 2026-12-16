package leetcode.arrays.lc_1460_make_two_arrays_equal_by_reversing_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2}.
 * Problem: Make Two Arrays Equal by Reversing Subarrays - https://leetcode.com/problems/make-two-arrays-equal-by-reversing-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2Test {

    private final Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2 solution = new Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = [1,2,3,4], arr = [2,4,1,3]
        // Output: true
        int[] target = new int[]{1, 2, 3, 4};
        int[] arr = new int[]{2, 4, 1, 3};
        boolean expected = true;

        boolean actual = solution.canBeEqual(target, arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = [7], arr = [7]
        // Output: true
        int[] target = new int[]{7};
        int[] arr = new int[]{7};
        boolean expected = true;

        boolean actual = solution.canBeEqual(target, arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  target = [3,7,9], arr = [3,7,11]
        // Output: false
        int[] target = new int[]{3, 7, 9};
        int[] arr = new int[]{3, 7, 11};
        boolean expected = false;

        boolean actual = solution.canBeEqual(target, arr);

        assertEquals(expected, actual);
    }
}
