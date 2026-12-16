package leetcode.arrays.lc_3471_find_the_largest_almost_missing_integer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3471_FindTheLargestAlmostMissingInteger_Approach2}.
 * Problem: Find the Largest Almost Missing Integer - https://leetcode.com/problems/find-the-largest-almost-missing-integer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3471_FindTheLargestAlmostMissingInteger_Approach2Test {

    private final Solution3471_FindTheLargestAlmostMissingInteger_Approach2 solution = new Solution3471_FindTheLargestAlmostMissingInteger_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,9,2,1,7], k = 3
        // Output: 7
        int[] nums = new int[]{3, 9, 2, 1, 7};
        int k = 3;
        int expected = 7;

        int actual = solution.largestInteger(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,9,7,2,1,7], k = 4
        // Output: 3
        int[] nums = new int[]{3, 9, 7, 2, 1, 7};
        int k = 4;
        int expected = 3;

        int actual = solution.largestInteger(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0,0], k = 1
        // Output: -1
        int[] nums = new int[]{0, 0};
        int k = 1;
        int expected = -1;

        int actual = solution.largestInteger(nums, k);

        assertEquals(expected, actual);
    }
}
