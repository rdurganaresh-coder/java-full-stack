package leetcode.backtracking.lc_1863_sum_of_all_subset_xor_totals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1863_SumOfAllSubsetXorTotals_Approach3}.
 * Problem: Sum of All Subset XOR Totals - https://leetcode.com/problems/sum-of-all-subset-xor-totals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1863_SumOfAllSubsetXorTotals_Approach3Test {

    private final Solution1863_SumOfAllSubsetXorTotals_Approach3 solution = new Solution1863_SumOfAllSubsetXorTotals_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3]
        // Output: 6
        int[] nums = new int[]{1, 3};
        int expected = 6;

        int actual = solution.subsetXORSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,1,6]
        // Output: 28
        int[] nums = new int[]{5, 1, 6};
        int expected = 28;

        int actual = solution.subsetXORSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,4,5,6,7,8]
        // Output: 480
        int[] nums = new int[]{3, 4, 5, 6, 7, 8};
        int expected = 480;

        int actual = solution.subsetXORSum(nums);

        assertEquals(expected, actual);
    }
}
