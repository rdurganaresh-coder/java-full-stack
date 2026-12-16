package leetcode.linked_list.lc_3510_minimum_pair_removal_to_sort_array_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3510_MinimumPairRemovalToSortArrayIi_Approach2}.
 * Problem: Minimum Pair Removal to Sort Array II - https://leetcode.com/problems/minimum-pair-removal-to-sort-array-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3510_MinimumPairRemovalToSortArrayIi_Approach2Test {

    private final Solution3510_MinimumPairRemovalToSortArrayIi_Approach2 solution = new Solution3510_MinimumPairRemovalToSortArrayIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,2,3,1]
        // Output: 2
        int[] nums = new int[]{5, 2, 3, 1};
        int expected = 2;

        int actual = solution.minimumPairRemoval(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,2]
        // Output: 0
        int[] nums = new int[]{1, 2, 2};
        int expected = 0;

        int actual = solution.minimumPairRemoval(nums);

        assertEquals(expected, actual);
    }
}
