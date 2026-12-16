package leetcode.two_pointers.lc_1984_minimum_difference_between_highest_and_lowest_of_k_scores.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3}.
 * Problem: Minimum Difference Between Highest and Lowest of K Scores - https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3Test {

    private final Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3 solution = new Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [90], k = 1
        // Output: 0
        int[] nums = new int[]{90};
        int k = 1;
        int expected = 0;

        int actual = solution.minimumDifference(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [9,4,1,7], k = 2
        // Output: 2
        int[] nums = new int[]{9, 4, 1, 7};
        int k = 2;
        int expected = 2;

        int actual = solution.minimumDifference(nums, k);

        assertEquals(expected, actual);
    }
}
