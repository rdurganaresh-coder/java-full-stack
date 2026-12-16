package leetcode.binary_search.lc_2389_longest_subsequence_with_limited_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2389_LongestSubsequenceWithLimitedSum}.
 * Problem: Longest Subsequence With Limited Sum - https://leetcode.com/problems/longest-subsequence-with-limited-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2389_LongestSubsequenceWithLimitedSumTest {

    private final Solution2389_LongestSubsequenceWithLimitedSum solution = new Solution2389_LongestSubsequenceWithLimitedSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,5,2,1], queries = [3,10,21]
        // Output: [2,3,4]
        int[] nums = new int[]{4, 5, 2, 1};
        int[] queries = new int[]{3, 10, 21};
        int[] expected = new int[]{2, 3, 4};

        int[] actual = solution.answerQueries(nums, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,4,5], queries = [1]
        // Output: [0]
        int[] nums = new int[]{2, 3, 4, 5};
        int[] queries = new int[]{1};
        int[] expected = new int[]{0};

        int[] actual = solution.answerQueries(nums, queries);

        assertArrayEquals(expected, actual);
    }
}
