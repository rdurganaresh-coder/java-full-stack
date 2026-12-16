package leetcode.arrays.lc_3224_minimum_array_changes_to_make_differences_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2}.
 * Problem: Minimum Array Changes to Make Differences Equal - https://leetcode.com/problems/minimum-array-changes-to-make-differences-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2Test {

    private final Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2 solution = new Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,0,1,2,4,3], k = 4
        // Output: 2
        int[] nums = new int[]{1, 0, 1, 2, 4, 3};
        int k = 4;
        int expected = 2;

        int actual = solution.minChanges(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,2,3,3,6,5,4], k = 6
        // Output: 2
        int[] nums = new int[]{0, 1, 2, 3, 3, 6, 5, 4};
        int k = 6;
        int expected = 2;

        int actual = solution.minChanges(nums, k);

        assertEquals(expected, actual);
    }
}
