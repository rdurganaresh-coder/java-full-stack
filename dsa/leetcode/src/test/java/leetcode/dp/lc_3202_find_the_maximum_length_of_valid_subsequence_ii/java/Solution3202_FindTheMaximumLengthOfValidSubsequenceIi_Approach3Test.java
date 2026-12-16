package leetcode.dp.lc_3202_find_the_maximum_length_of_valid_subsequence_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3}.
 * Problem: Find the Maximum Length of Valid Subsequence II - https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3Test {

    private final Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3 solution = new Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5], k = 2
        // Output: 5
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int k = 2;
        int expected = 5;

        int actual = solution.maximumLength(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,4,2,3,1,4], k = 3
        // Output: 4
        int[] nums = new int[]{1, 4, 2, 3, 1, 4};
        int k = 3;
        int expected = 4;

        int actual = solution.maximumLength(nums, k);

        assertEquals(expected, actual);
    }
}
