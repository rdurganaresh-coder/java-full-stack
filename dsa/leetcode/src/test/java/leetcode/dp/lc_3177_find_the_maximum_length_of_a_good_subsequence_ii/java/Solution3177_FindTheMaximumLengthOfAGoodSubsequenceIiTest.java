package leetcode.dp.lc_3177_find_the_maximum_length_of_a_good_subsequence_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIi}.
 * Problem: Find the Maximum Length of a Good Subsequence II - https://leetcode.com/problems/find-the-maximum-length-of-a-good-subsequence-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIiTest {

    private final Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIi solution = new Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1,1,3], k = 2
        // Output: 4
        int[] nums = new int[]{1, 2, 1, 1, 3};
        int k = 2;
        int expected = 4;

        int actual = solution.maximumLength(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5,1], k = 0
        // Output: 2
        int[] nums = new int[]{1, 2, 3, 4, 5, 1};
        int k = 0;
        int expected = 2;

        int actual = solution.maximumLength(nums, k);

        assertEquals(expected, actual);
    }
}
