package leetcode.heaps.lc_0659_split_array_into_consecutive_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0659_SplitArrayIntoConsecutiveSubsequences}.
 * Problem: Split Array into Consecutive Subsequences - https://leetcode.com/problems/split-array-into-consecutive-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0659_SplitArrayIntoConsecutiveSubsequencesTest {

    private final Solution0659_SplitArrayIntoConsecutiveSubsequences solution = new Solution0659_SplitArrayIntoConsecutiveSubsequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,3,4,5]
        // Output: true
        int[] nums = new int[]{1, 2, 3, 3, 4, 5};
        boolean expected = true;

        boolean actual = solution.isPossible(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,3,4,4,5,5]
        // Output: true
        int[] nums = new int[]{1, 2, 3, 3, 4, 4, 5, 5};
        boolean expected = true;

        boolean actual = solution.isPossible(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4,4,5]
        // Output: false
        int[] nums = new int[]{1, 2, 3, 4, 4, 5};
        boolean expected = false;

        boolean actual = solution.isPossible(nums);

        assertEquals(expected, actual);
    }
}
