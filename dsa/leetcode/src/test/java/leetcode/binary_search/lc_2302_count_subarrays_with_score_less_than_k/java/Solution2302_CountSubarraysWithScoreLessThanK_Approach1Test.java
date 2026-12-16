package leetcode.binary_search.lc_2302_count_subarrays_with_score_less_than_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2302_CountSubarraysWithScoreLessThanK_Approach1}.
 * Problem: Count Subarrays With Score Less Than K - https://leetcode.com/problems/count-subarrays-with-score-less-than-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2302_CountSubarraysWithScoreLessThanK_Approach1Test {

    private final Solution2302_CountSubarraysWithScoreLessThanK_Approach1 solution = new Solution2302_CountSubarraysWithScoreLessThanK_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,4,3,5], k = 10
        // Output: 6
        int[] nums = new int[]{2, 1, 4, 3, 5};
        long k = 10L;
        long expected = 6L;

        long actual = solution.countSubarrays(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1], k = 5
        // Output: 5
        int[] nums = new int[]{1, 1, 1};
        long k = 5L;
        long expected = 5L;

        long actual = solution.countSubarrays(nums, k);

        assertEquals(expected, actual);
    }
}
