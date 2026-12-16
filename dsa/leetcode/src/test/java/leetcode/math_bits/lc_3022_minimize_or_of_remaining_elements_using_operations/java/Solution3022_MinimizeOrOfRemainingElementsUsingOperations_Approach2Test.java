package leetcode.math_bits.lc_3022_minimize_or_of_remaining_elements_using_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach2}.
 * Problem: Minimize OR of Remaining Elements Using Operations - https://leetcode.com/problems/minimize-or-of-remaining-elements-using-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach2Test {

    private final Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach2 solution = new Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,5,3,2,7], k = 2
        // Output: 3
        int[] nums = new int[]{3, 5, 3, 2, 7};
        int k = 2;
        int expected = 3;

        int actual = solution.minOrAfterOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [7,3,15,14,2,8], k = 4
        // Output: 2
        int[] nums = new int[]{7, 3, 15, 14, 2, 8};
        int k = 4;
        int expected = 2;

        int actual = solution.minOrAfterOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [10,7,10,3,9,14,9,4], k = 1
        // Output: 15
        int[] nums = new int[]{10, 7, 10, 3, 9, 14, 9, 4};
        int k = 1;
        int expected = 15;

        int actual = solution.minOrAfterOperations(nums, k);

        assertEquals(expected, actual);
    }
}
