package leetcode.dp.lc_3149_find_the_minimum_cost_array_permutation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3149_FindTheMinimumCostArrayPermutation_Approach2}.
 * Problem: Find the Minimum Cost Array Permutation - https://leetcode.com/problems/find-the-minimum-cost-array-permutation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3149_FindTheMinimumCostArrayPermutation_Approach2Test {

    private final Solution3149_FindTheMinimumCostArrayPermutation_Approach2 solution = new Solution3149_FindTheMinimumCostArrayPermutation_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,0,2]
        // Output: [0,1,2]
        int[] nums = new int[]{1, 0, 2};
        int[] expected = new int[]{0, 1, 2};

        int[] actual = solution.findPermutation(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,2,1]
        // Output: [0,2,1]
        int[] nums = new int[]{0, 2, 1};
        int[] expected = new int[]{0, 2, 1};

        int[] actual = solution.findPermutation(nums);

        assertArrayEquals(expected, actual);
    }
}
