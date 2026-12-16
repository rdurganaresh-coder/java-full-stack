package leetcode.dp.lc_3201_find_the_maximum_length_of_valid_subsequence_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2}.
 * Problem: Find the Maximum Length of Valid Subsequence I - https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2Test {

    private final Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2 solution = new Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 4;

        int actual = solution.maximumLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,1,1,2,1,2]
        // Output: 6
        int[] nums = new int[]{1, 2, 1, 1, 2, 1, 2};
        int expected = 6;

        int actual = solution.maximumLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,3]
        // Output: 2
        int[] nums = new int[]{1, 3};
        int expected = 2;

        int actual = solution.maximumLength(nums);

        assertEquals(expected, actual);
    }
}
