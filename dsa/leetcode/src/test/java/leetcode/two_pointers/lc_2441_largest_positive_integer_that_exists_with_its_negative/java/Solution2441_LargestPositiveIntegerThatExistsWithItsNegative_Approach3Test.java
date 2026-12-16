package leetcode.two_pointers.lc_2441_largest_positive_integer_that_exists_with_its_negative.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3}.
 * Problem: Largest Positive Integer That Exists With Its Negative - https://leetcode.com/problems/largest-positive-integer-that-exists-with-its-negative/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3Test {

    private final Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3 solution = new Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-1,2,-3,3]
        // Output: 3
        int[] nums = new int[]{-1, 2, -3, 3};
        int expected = 3;

        int actual = solution.findMaxK(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,10,6,7,-7,1]
        // Output: 7
        int[] nums = new int[]{-1, 10, 6, 7, -7, 1};
        int expected = 7;

        int actual = solution.findMaxK(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-10,8,6,7,-2,-3]
        // Output: -1
        int[] nums = new int[]{-10, 8, 6, 7, -2, -3};
        int expected = -1;

        int actual = solution.findMaxK(nums);

        assertEquals(expected, actual);
    }
}
