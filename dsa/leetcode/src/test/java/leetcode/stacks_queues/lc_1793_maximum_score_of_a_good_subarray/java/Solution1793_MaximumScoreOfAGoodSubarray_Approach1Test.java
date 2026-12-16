package leetcode.stacks_queues.lc_1793_maximum_score_of_a_good_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1793_MaximumScoreOfAGoodSubarray_Approach1}.
 * Problem: Maximum Score of a Good Subarray - https://leetcode.com/problems/maximum-score-of-a-good-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1793_MaximumScoreOfAGoodSubarray_Approach1Test {

    private final Solution1793_MaximumScoreOfAGoodSubarray_Approach1 solution = new Solution1793_MaximumScoreOfAGoodSubarray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,4,3,7,4,5], k = 3
        // Output: 15
        int[] nums = new int[]{1, 4, 3, 7, 4, 5};
        int k = 3;
        int expected = 15;

        int actual = solution.maximumScore(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,5,4,5,4,1,1,1], k = 0
        // Output: 20
        int[] nums = new int[]{5, 5, 4, 5, 4, 1, 1, 1};
        int k = 0;
        int expected = 20;

        int actual = solution.maximumScore(nums, k);

        assertEquals(expected, actual);
    }
}
