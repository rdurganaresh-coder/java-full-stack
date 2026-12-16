package leetcode.dp.lc_2915_length_of_the_longest_subsequence_that_sums_to_target.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget}.
 * Problem: Length of the Longest Subsequence That Sums to Target - https://leetcode.com/problems/length-of-the-longest-subsequence-that-sums-to-target/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2915_LengthOfTheLongestSubsequenceThatSumsToTargetTest {

    private final Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget solution = new Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5], target = 9
        // Output: 3
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        int target = 9;
        int expected = 3;

        int actual = solution.lengthOfLongestSubsequence(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,1,3,2,1,5], target = 7
        // Output: 4
        List<Integer> nums = new ArrayList<>(List.of(4, 1, 3, 2, 1, 5));
        int target = 7;
        int expected = 4;

        int actual = solution.lengthOfLongestSubsequence(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,5,4,5], target = 3
        // Output: -1
        List<Integer> nums = new ArrayList<>(List.of(1, 1, 5, 4, 5));
        int target = 3;
        int expected = -1;

        int actual = solution.lengthOfLongestSubsequence(nums, target);

        assertEquals(expected, actual);
    }
}
