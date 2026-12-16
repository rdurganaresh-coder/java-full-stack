package leetcode.arrays.lc_2784_check_if_array_is_good.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2784_CheckIfArrayIsGood_Approach1}.
 * Problem: Check if Array is Good - https://leetcode.com/problems/check-if-array-is-good/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2784_CheckIfArrayIsGood_Approach1Test {

    private final Solution2784_CheckIfArrayIsGood_Approach1 solution = new Solution2784_CheckIfArrayIsGood_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2, 1, 3]
        // Output: false
        int[] nums = new int[]{2, 1, 3};
        boolean expected = false;

        boolean actual = solution.isGood(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1, 3, 3, 2]
        // Output: true
        int[] nums = new int[]{1, 3, 3, 2};
        boolean expected = true;

        boolean actual = solution.isGood(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1, 1]
        // Output: true
        int[] nums = new int[]{1, 1};
        boolean expected = true;

        boolean actual = solution.isGood(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  nums = [3, 4, 4, 1, 2, 1]
        // Output: false
        int[] nums = new int[]{3, 4, 4, 1, 2, 1};
        boolean expected = false;

        boolean actual = solution.isGood(nums);

        assertEquals(expected, actual);
    }
}
