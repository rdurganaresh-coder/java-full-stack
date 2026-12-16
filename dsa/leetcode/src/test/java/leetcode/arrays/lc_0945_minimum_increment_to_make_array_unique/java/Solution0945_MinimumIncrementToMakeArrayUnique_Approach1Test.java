package leetcode.arrays.lc_0945_minimum_increment_to_make_array_unique.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0945_MinimumIncrementToMakeArrayUnique_Approach1}.
 * Problem: Minimum Increment to Make Array Unique - https://leetcode.com/problems/minimum-increment-to-make-array-unique/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0945_MinimumIncrementToMakeArrayUnique_Approach1Test {

    private final Solution0945_MinimumIncrementToMakeArrayUnique_Approach1 solution = new Solution0945_MinimumIncrementToMakeArrayUnique_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,2]
        // Output: 1
        int[] nums = new int[]{1, 2, 2};
        int expected = 1;

        int actual = solution.minIncrementForUnique(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,2,1,2,1,7]
        // Output: 6
        int[] nums = new int[]{3, 2, 1, 2, 1, 7};
        int expected = 6;

        int actual = solution.minIncrementForUnique(nums);

        assertEquals(expected, actual);
    }
}
