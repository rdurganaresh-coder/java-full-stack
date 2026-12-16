package leetcode.dp.lc_0376_wiggle_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0376_WiggleSubsequence}.
 * Problem: Wiggle Subsequence - https://leetcode.com/problems/wiggle-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0376_WiggleSubsequenceTest {

    private final Solution0376_WiggleSubsequence solution = new Solution0376_WiggleSubsequence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,7,4,9,2,5]
        // Output: 6
        int[] nums = new int[]{1, 7, 4, 9, 2, 5};
        int expected = 6;

        int actual = solution.wiggleMaxLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,17,5,10,13,15,10,5,16,8]
        // Output: 7
        int[] nums = new int[]{1, 17, 5, 10, 13, 15, 10, 5, 16, 8};
        int expected = 7;

        int actual = solution.wiggleMaxLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4,5,6,7,8,9]
        // Output: 2
        int[] nums = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
        int expected = 2;

        int actual = solution.wiggleMaxLength(nums);

        assertEquals(expected, actual);
    }
}
