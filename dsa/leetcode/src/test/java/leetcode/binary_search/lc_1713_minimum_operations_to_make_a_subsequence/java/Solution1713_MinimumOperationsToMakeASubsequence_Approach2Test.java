package leetcode.binary_search.lc_1713_minimum_operations_to_make_a_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1713_MinimumOperationsToMakeASubsequence_Approach2}.
 * Problem: Minimum Operations to Make a Subsequence - https://leetcode.com/problems/minimum-operations-to-make-a-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1713_MinimumOperationsToMakeASubsequence_Approach2Test {

    private final Solution1713_MinimumOperationsToMakeASubsequence_Approach2 solution = new Solution1713_MinimumOperationsToMakeASubsequence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = [5,1,3], arr = [9,4,2,3,4]
        // Output: 2
        int[] target = new int[]{5, 1, 3};
        int[] arr = new int[]{9, 4, 2, 3, 4};
        int expected = 2;

        int actual = solution.minOperations(target, arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = [6,4,8,1,3,2], arr = [4,7,6,2,3,8,6,1]
        // Output: 3
        int[] target = new int[]{6, 4, 8, 1, 3, 2};
        int[] arr = new int[]{4, 7, 6, 2, 3, 8, 6, 1};
        int expected = 3;

        int actual = solution.minOperations(target, arr);

        assertEquals(expected, actual);
    }
}
