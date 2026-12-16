package leetcode.dp.lc_2163_minimum_difference_in_sums_after_removal_of_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2}.
 * Problem: Minimum Difference in Sums After Removal of Elements - https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2Test {

    private final Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2 solution = new Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,2]
        // Output: -1
        int[] nums = new int[]{3, 1, 2};
        long expected = -1L;

        long actual = solution.minimumDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [7,9,5,8,1,3]
        // Output: 1
        int[] nums = new int[]{7, 9, 5, 8, 1, 3};
        long expected = 1L;

        long actual = solution.minimumDifference(nums);

        assertEquals(expected, actual);
    }
}
