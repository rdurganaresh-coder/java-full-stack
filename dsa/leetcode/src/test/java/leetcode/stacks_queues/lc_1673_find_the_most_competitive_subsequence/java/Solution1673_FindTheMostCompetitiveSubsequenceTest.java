package leetcode.stacks_queues.lc_1673_find_the_most_competitive_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1673_FindTheMostCompetitiveSubsequence}.
 * Problem: Find the Most Competitive Subsequence - https://leetcode.com/problems/find-the-most-competitive-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1673_FindTheMostCompetitiveSubsequenceTest {

    private final Solution1673_FindTheMostCompetitiveSubsequence solution = new Solution1673_FindTheMostCompetitiveSubsequence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,5,2,6], k = 2
        // Output: [2,6]
        int[] nums = new int[]{3, 5, 2, 6};
        int k = 2;
        int[] expected = new int[]{2, 6};

        int[] actual = solution.mostCompetitive(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,3,3,5,4,9,6], k = 4
        // Output: [2,3,3,4]
        int[] nums = new int[]{2, 4, 3, 3, 5, 4, 9, 6};
        int k = 4;
        int[] expected = new int[]{2, 3, 3, 4};

        int[] actual = solution.mostCompetitive(nums, k);

        assertArrayEquals(expected, actual);
    }
}
