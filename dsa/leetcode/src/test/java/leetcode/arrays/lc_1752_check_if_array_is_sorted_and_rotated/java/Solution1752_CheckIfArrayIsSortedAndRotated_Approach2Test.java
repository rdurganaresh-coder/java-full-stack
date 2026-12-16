package leetcode.arrays.lc_1752_check_if_array_is_sorted_and_rotated.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1752_CheckIfArrayIsSortedAndRotated_Approach2}.
 * Problem: Check if Array Is Sorted and Rotated - https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1752_CheckIfArrayIsSortedAndRotated_Approach2Test {

    private final Solution1752_CheckIfArrayIsSortedAndRotated_Approach2 solution = new Solution1752_CheckIfArrayIsSortedAndRotated_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,4,5,1,2]
        // Output: true
        int[] nums = new int[]{3, 4, 5, 1, 2};
        boolean expected = true;

        boolean actual = solution.check(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,3,4]
        // Output: false
        int[] nums = new int[]{2, 1, 3, 4};
        boolean expected = false;

        boolean actual = solution.check(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3]
        // Output: true
        int[] nums = new int[]{1, 2, 3};
        boolean expected = true;

        boolean actual = solution.check(nums);

        assertEquals(expected, actual);
    }
}
